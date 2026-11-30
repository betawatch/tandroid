// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.OvershootInterpolator;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class jqb extends View {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    Path e;
    public final ArrayList f;
    public float h;
    public float n;
    public final /* synthetic */ kqb r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jqb(kqb kqbVar, Context context) {
        super(context);
        this.r = kqbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.d = 0L;
        this.e = new Path();
        this.f = new ArrayList();
        paint.setStyle(Paint.Style.FILL);
    }

    public final void a(RectF rectF) {
        if (rectF.isEmpty()) {
            return;
        }
        this.f.add(new Rect((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom)));
    }

    public final boolean b(MotionEvent motionEvent) {
        kqb kqbVar = this.r;
        if (kqbVar.w() && !kqbVar.i) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
                this.d = System.currentTimeMillis();
            } else if (action == 1 && System.currentTimeMillis() - this.d < 200 && vxe.b((int) this.b, (int) this.c, (int) motionEvent.getX(), (int) motionEvent.getY()) < kqbVar.m) {
                kqbVar.J(motionEvent.getRawX(), motionEvent.getRawY());
                kqbVar.t();
                kqbVar.e(false);
                return true;
            }
        }
        return false;
    }

    public final void c() {
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.f;
            if (arrayList.isEmpty()) {
                return;
            }
            arrayList.clear();
            setSystemGestureExclusionRects(arrayList);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        ViewGroup viewGroup;
        super.invalidate();
        kqb kqbVar = this.r;
        if (!kqbVar.i0 || (viewGroup = kqbVar.F) == null) {
            return;
        }
        viewGroup.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [android.view.View, jqb] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        qbb qbbVar;
        int i;
        char c;
        ?? r19;
        float f;
        float f2;
        int i2;
        boolean isRtlCharAt;
        boolean z;
        boolean z2;
        boolean isRtlCharAt2;
        kqb kqbVar = this.r;
        qbb qbbVar2 = kqbVar.m0;
        OvershootInterpolator overshootInterpolator = kqbVar.c0;
        RectF rectF = kqbVar.S;
        RectF rectF2 = kqbVar.T;
        mj2 mj2Var = kqbVar.a0;
        if (kqbVar.w()) {
            int M = hl.M(22.0f);
            int i3 = kqbVar.x;
            kqbVar.M();
            fqb fqbVar = kqbVar.W;
            Paint paint = this.a;
            if (fqbVar != null) {
                canvas.save();
                int[] k = kqbVar.k();
                f = 2.0f;
                float f3 = k[1] + kqbVar.b;
                c = 1;
                float f4 = k[0] + kqbVar.a;
                canvas.translate(f4, f3);
                fqb fqbVar2 = kqbVar.W;
                f2 = 8.0f;
                a77 messageObject = fqbVar2 instanceof fc2 ? ((fc2) fqbVar2).getMessageObject() : null;
                if (messageObject == null || !messageObject.O3()) {
                    paint.setColor(kqbVar.s(xrb.mg));
                } else {
                    paint.setColor(kqbVar.s(xrb.Nc));
                }
                int length = kqbVar.r(kqbVar.W, false).length();
                int i4 = kqbVar.v;
                if (i4 >= 0 && i4 <= length) {
                    kqbVar.h(i4, mj2Var, false);
                    Layout layout = (Layout) mj2Var.d;
                    if (layout != null) {
                        boolean z3 = false;
                        int i5 = kqbVar.v - mj2Var.a;
                        int length2 = layout.getText().length();
                        if (i5 > length2) {
                            i5 = length2;
                        }
                        int lineForOffset = layout.getLineForOffset(i5);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i5);
                        qbbVar = qbbVar2;
                        int lineBottom = (int) (layout.getLineBottom(lineForOffset) + mj2Var.b);
                        float f5 = primaryHorizontal + mj2Var.c;
                        Rect rect = (Rect) mj2Var.e;
                        if (rect != null) {
                            f5 = rect.right - kqbVar.a;
                            lineBottom = rect.bottom - kqbVar.b;
                            isRtlCharAt2 = false;
                        } else {
                            isRtlCharAt2 = layout.isRtlCharAt(kqbVar.v);
                        }
                        float f6 = lineBottom;
                        float f7 = f3 + f6;
                        if (f7 <= kqbVar.d0 + i3 || f7 >= kqbVar.F.getMeasuredHeight()) {
                            i = i3;
                            rectF2.setEmpty();
                            z = z3;
                        } else if (isRtlCharAt2) {
                            i = i3;
                            canvas.save();
                            float f8 = M;
                            canvas.translate(f5 - f8, f6);
                            float interpolation = overshootInterpolator.getInterpolation(kqbVar.V);
                            float f9 = f8 / 2.0f;
                            canvas.scale(interpolation, interpolation, f9, f9);
                            this.e.reset();
                            Path path = this.e;
                            Path.Direction direction = Path.Direction.CCW;
                            path.addCircle(f9, f9, f9, direction);
                            this.e.addRect(f9, 0.0f, f8, f9, direction);
                            canvas.drawPath(this.e, paint);
                            canvas.restore();
                            float f10 = f4 + f5;
                            rectF2.set(f10 - f8, f7 - f8, f10, f7 + f8);
                            rectF2.inset(-hl.M(8.0f), -hl.M(8.0f));
                            z = z3;
                        } else {
                            canvas.save();
                            canvas.translate(f5, f6);
                            float interpolation2 = overshootInterpolator.getInterpolation(kqbVar.V);
                            float f11 = M;
                            float f12 = f11 / 2.0f;
                            canvas.scale(interpolation2, interpolation2, f12, f12);
                            this.e.reset();
                            Path path2 = this.e;
                            i = i3;
                            Path.Direction direction2 = Path.Direction.CCW;
                            path2.addCircle(f12, f12, f12, direction2);
                            this.e.addRect(0.0f, 0.0f, f12, f12, direction2);
                            canvas.drawPath(this.e, paint);
                            canvas.restore();
                            float f13 = f4 + f5;
                            rectF2.set(f13, f7 - f11, f13 + f11, f7 + f11);
                            rectF2.inset(-hl.M(8.0f), -hl.M(8.0f));
                            i2 = 1;
                            z2 = z3;
                            canvas.restore();
                            r19 = z2;
                        }
                        i2 = z ? 1 : 0;
                        z2 = z;
                        canvas.restore();
                        r19 = z2;
                    }
                }
                qbbVar = qbbVar2;
                i = i3;
                z = false;
                i2 = z ? 1 : 0;
                z2 = z;
                canvas.restore();
                r19 = z2;
            } else {
                qbbVar = qbbVar2;
                i = i3;
                c = 1;
                r19 = 0;
                f = 2.0f;
                f2 = 8.0f;
                i2 = 0;
            }
            kqbVar.N();
            if (kqbVar.W != null) {
                canvas.save();
                int[] k2 = kqbVar.k();
                float f14 = k2[c] + kqbVar.b;
                float f15 = k2[r19] + kqbVar.a;
                canvas.translate(f15, f14);
                boolean z4 = r19;
                int length3 = kqbVar.r(kqbVar.W, z4).length();
                int i6 = kqbVar.u;
                if (i6 >= 0 && i6 <= length3) {
                    kqbVar.h(i6, mj2Var, z4);
                    Layout layout2 = (Layout) mj2Var.d;
                    if (layout2 != null) {
                        int i7 = kqbVar.u - mj2Var.a;
                        int lineForOffset2 = layout2.getLineForOffset(i7);
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(i7);
                        int lineBottom2 = (int) (layout2.getLineBottom(lineForOffset2) + mj2Var.b);
                        float f16 = primaryHorizontal2 + mj2Var.c;
                        Rect rect2 = (Rect) mj2Var.e;
                        if (rect2 != null) {
                            f16 = rect2.left - kqbVar.a;
                            lineBottom2 = rect2.bottom - kqbVar.b;
                            isRtlCharAt = false;
                        } else {
                            isRtlCharAt = layout2.isRtlCharAt(kqbVar.u);
                        }
                        float f17 = lineBottom2;
                        float f18 = f14 + f17;
                        if (f18 <= i + kqbVar.d0 || f18 >= kqbVar.F.getMeasuredHeight()) {
                            if (f18 > 0.0f && f18 - kqbVar.l() < kqbVar.F.getMeasuredHeight()) {
                                i2++;
                            }
                            rectF.setEmpty();
                        } else if (isRtlCharAt) {
                            canvas.save();
                            canvas.translate(f16, f17);
                            float interpolation3 = overshootInterpolator.getInterpolation(kqbVar.V);
                            float f19 = M;
                            float f20 = f19 / f;
                            canvas.scale(interpolation3, interpolation3, f20, f20);
                            this.e.reset();
                            Path path3 = this.e;
                            Path.Direction direction3 = Path.Direction.CCW;
                            path3.addCircle(f20, f20, f20, direction3);
                            this.e.addRect(0.0f, 0.0f, f20, f20, direction3);
                            canvas.drawPath(this.e, paint);
                            canvas.restore();
                            float f21 = f15 + f16;
                            rectF.set(f21, f18 - f19, f21 + f19, f18 + f19);
                            rectF.inset(-hl.M(f2), -hl.M(f2));
                        } else {
                            canvas.save();
                            float f22 = M;
                            canvas.translate(f16 - f22, f17);
                            float interpolation4 = overshootInterpolator.getInterpolation(kqbVar.V);
                            float f23 = f22 / f;
                            canvas.scale(interpolation4, interpolation4, f23, f23);
                            this.e.reset();
                            Path path4 = this.e;
                            Path.Direction direction4 = Path.Direction.CCW;
                            path4.addCircle(f23, f23, f23, direction4);
                            this.e.addRect(f23, 0.0f, f22, f23, direction4);
                            canvas.drawPath(this.e, paint);
                            canvas.restore();
                            float f24 = f15 + f16;
                            rectF.set(f24 - f22, f18 - f22, f24, f18 + f22);
                            rectF.inset(-hl.M(f2), -hl.M(f2));
                            i2++;
                        }
                    }
                }
                canvas.restore();
            }
            if (Build.VERSION.SDK_INT >= 29) {
                ArrayList arrayList = this.f;
                arrayList.clear();
                a(rectF);
                a(rectF2);
                setSystemGestureExclusionRects(arrayList);
            }
            if (i2 != 0 && kqbVar.i) {
                if (!kqbVar.j) {
                    kqbVar.M();
                }
                kqbVar.T(kqbVar.b0);
                if (kqbVar.I != kqbVar.H || kqbVar.L != kqbVar.K) {
                    invalidate();
                }
            }
            if (!kqbVar.Q) {
                hl.r(qbbVar);
                hl.d3(qbbVar);
            }
            dm4 dm4Var = kqbVar.Y;
            if (dm4Var != null) {
                dm4Var.invalidateContentRect();
                dm4 dm4Var2 = kqbVar.Y;
                if (dm4Var2 != null) {
                    dm4Var2.c();
                }
            }
            if (kqbVar.k) {
                invalidate();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        if (r15 != 3) goto L288;
     */
    /* JADX WARN: Removed duplicated region for block: B:248:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x012c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        boolean z;
        float f;
        float f2;
        int j;
        char charAt;
        char charAt2;
        kqb kqbVar = this.r;
        qbb qbbVar = kqbVar.m0;
        vpb vpbVar = kqbVar.e0;
        mj2 mj2Var = kqbVar.a0;
        boolean z2 = false;
        if (kqbVar.w()) {
            if (motionEvent.getPointerCount() > 1) {
                return kqbVar.i;
            }
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int i = kqbVar.b0 - x;
            kqbVar.b0 = x;
            int action = motionEvent.getAction();
            if (action == 0) {
                if (!kqbVar.i) {
                    float f3 = x;
                    float f4 = y;
                    if (kqbVar.S.contains(f3, f4)) {
                        kqbVar.N();
                        if (kqbVar.W != null) {
                            kqbVar.i = true;
                            kqbVar.j = true;
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A = kqbVar.A(kqbVar.u);
                            float l = kqbVar.l() / 2;
                            int[] k = kqbVar.k();
                            if (kqbVar.h0) {
                                kqbVar.f = ((A[0] + kqbVar.a) + k[0]) - x;
                            } else {
                                kqbVar.f = 0.0f;
                            }
                            kqbVar.g = (((A[1] + kqbVar.b) + k[1]) - y) - l;
                            kqbVar.t();
                            kqbVar.C.invalidate();
                            return true;
                        }
                    } else {
                        if (!kqbVar.T.contains(f3, f4)) {
                            kqbVar.i = false;
                            kqbVar.e = true;
                            return kqbVar.i;
                        }
                        kqbVar.M();
                        if (kqbVar.W != null) {
                            kqbVar.i = true;
                            kqbVar.j = false;
                            ViewParent parent3 = getParent();
                            if (parent3 != null) {
                                parent3.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A2 = kqbVar.A(kqbVar.v);
                            float l2 = kqbVar.l() / 2;
                            int[] k2 = kqbVar.k();
                            kqbVar.f = ((A2[0] + kqbVar.a) + k2[0]) - x;
                            kqbVar.g = (((A2[1] + kqbVar.b) + k2[1]) - y) - l2;
                            kqbVar.T(kqbVar.b0);
                            kqbVar.t();
                            kqbVar.C.invalidate();
                            return true;
                        }
                    }
                }
                return true;
            }
            if (action != 1) {
                if (action == 2) {
                    if (kqbVar.i) {
                        if (kqbVar.j) {
                            kqbVar.N();
                        } else {
                            kqbVar.M();
                        }
                        if (kqbVar.W == null) {
                            return kqbVar.i;
                        }
                        int i2 = (int) (x + kqbVar.f);
                        int i3 = (int) (y + kqbVar.g);
                        boolean O = kqbVar.O(i2, i3);
                        if (kqbVar.W != null) {
                            if (kqbVar.j) {
                                kqbVar.h(kqbVar.u, mj2Var, false);
                            } else {
                                kqbVar.h(kqbVar.v, mj2Var, false);
                            }
                            if (((Layout) mj2Var.d) != null) {
                                float f5 = mj2Var.b;
                                fqb fqbVar = kqbVar.W;
                                int[] k3 = kqbVar.k();
                                int i4 = i3 - k3[1];
                                int i5 = i2 - k3[0];
                                boolean z3 = kqbVar.E != null;
                                boolean z4 = z3 && y - kqbVar.m > kqbVar.F.getMeasuredHeight() - kqbVar.n() && (kqbVar.j0 || kqbVar.Z || kqbVar.W.getBottom() > kqbVar.F.getMeasuredHeight() - kqbVar.n());
                                if (z3) {
                                    if (y < kqbVar.o() + ((View) kqbVar.F.getParent()).getTop() && (kqbVar.Z || kqbVar.W.getTop() < kqbVar.o())) {
                                        z = true;
                                        if (!z4 || z) {
                                            if (!kqbVar.N) {
                                                kqbVar.N = true;
                                                hl.d3(vpbVar);
                                            }
                                            kqbVar.O = z4;
                                            if (z4) {
                                                f = -kqbVar.W.getTop();
                                                f2 = kqbVar.g;
                                            } else {
                                                f = kqbVar.F.getMeasuredHeight() - kqbVar.W.getTop();
                                                f2 = kqbVar.g;
                                            }
                                            i4 = (int) (f + f2);
                                        } else if (kqbVar.N) {
                                            kqbVar.N = false;
                                            hl.r(vpbVar);
                                        }
                                        j = kqbVar.j(i5, i4, kqbVar.a, kqbVar.b, kqbVar.W, false);
                                        if (j >= 0) {
                                            if (kqbVar.R) {
                                                if (!O) {
                                                    if (j < kqbVar.u) {
                                                        kqbVar.R = false;
                                                        kqbVar.j = true;
                                                        kqbVar.t();
                                                    } else if (j > kqbVar.v) {
                                                        kqbVar.R = false;
                                                        kqbVar.j = false;
                                                        kqbVar.t();
                                                    }
                                                }
                                            }
                                            if (kqbVar.j) {
                                                if (kqbVar.u != j && kqbVar.b(j)) {
                                                    CharSequence r = kqbVar.r(kqbVar.W, false);
                                                    kqbVar.h(j, mj2Var, false);
                                                    Layout layout = (Layout) mj2Var.d;
                                                    kqbVar.h(kqbVar.u, mj2Var, false);
                                                    Layout layout2 = (Layout) mj2Var.d;
                                                    if (layout != null && layout2 != null) {
                                                        int i6 = j;
                                                        while (true) {
                                                            int i7 = i6 - 1;
                                                            if (i7 < 0 || !kqb.x(r.charAt(i7))) {
                                                                break;
                                                            }
                                                            i6--;
                                                        }
                                                        int lineForOffset = layout2.getLineForOffset(i6);
                                                        int lineForOffset2 = layout2.getLineForOffset(kqbVar.u);
                                                        int lineForOffset3 = layout2.getLineForOffset(j);
                                                        if (O || layout != layout2 || (lineForOffset3 != layout2.getLineForOffset(kqbVar.u) && lineForOffset3 == lineForOffset)) {
                                                            kqbVar.z(j, i6, O, kqbVar.a0.b, f5, fqbVar);
                                                            hl.X3(kqbVar.C);
                                                            kqbVar.v();
                                                        } else if (-1 == layout2.getParagraphDirection(layout2.getLineForOffset(j)) || layout2.isRtlCharAt(j) || lineForOffset != lineForOffset2 || lineForOffset3 != lineForOffset) {
                                                            kqbVar.u = j;
                                                            int i8 = kqbVar.v;
                                                            if (j > i8) {
                                                                kqbVar.v = j;
                                                                kqbVar.u = i8;
                                                                kqbVar.j = false;
                                                            }
                                                            hl.X3(kqbVar.C);
                                                            kqbVar.v();
                                                        } else {
                                                            int i9 = j;
                                                            while (true) {
                                                                int i10 = i9 + 1;
                                                                if (i10 >= r.length() || !kqb.x(r.charAt(i10))) {
                                                                    break;
                                                                }
                                                                i9 = i10;
                                                            }
                                                            int abs = Math.abs(j - i6);
                                                            int abs2 = Math.abs(j - i9);
                                                            if (kqbVar.y) {
                                                                kqbVar.y = i >= 0;
                                                            }
                                                            int i11 = j - 1;
                                                            boolean z5 = i11 > 0 && kqb.x(r.charAt(i11));
                                                            if (j >= r.length()) {
                                                                j = r.length();
                                                                charAt = '\n';
                                                            } else {
                                                                charAt = r.charAt(j);
                                                            }
                                                            if (kqbVar.u >= r.length()) {
                                                                kqbVar.u = r.length();
                                                                charAt2 = '\n';
                                                            } else {
                                                                charAt2 = r.charAt(kqbVar.u);
                                                            }
                                                            int i12 = kqbVar.u;
                                                            if ((j < i12 && abs < abs2) || ((j > i12 && i < 0) || !kqb.x(charAt) || ((kqb.x(charAt2) && !kqbVar.y) || j == 0 || !z5 || charAt2 == '\n'))) {
                                                                if (!kqbVar.y || j != 1) {
                                                                    if (j >= kqbVar.u || !kqb.x(charAt) || ((kqb.x(charAt2) && !kqbVar.y) || charAt2 == '\n')) {
                                                                        kqbVar.u = j;
                                                                        i6 = j;
                                                                    } else {
                                                                        kqbVar.u = i6;
                                                                        kqbVar.y = true;
                                                                    }
                                                                    int i13 = kqbVar.v;
                                                                    if (i6 > i13) {
                                                                        kqbVar.v = i6;
                                                                        kqbVar.u = i13;
                                                                        kqbVar.j = false;
                                                                    }
                                                                    hl.X3(kqbVar.C);
                                                                    kqbVar.v();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                kqbVar.E();
                                            } else {
                                                if (j != kqbVar.v && kqbVar.b(j)) {
                                                    CharSequence r2 = kqbVar.r(kqbVar.W, false);
                                                    int i14 = j;
                                                    while (i14 < r2.length() && kqb.x(r2.charAt(i14))) {
                                                        i14++;
                                                    }
                                                    kqbVar.h(j, mj2Var, false);
                                                    Layout layout3 = (Layout) mj2Var.d;
                                                    kqbVar.h(kqbVar.v, mj2Var, false);
                                                    Layout layout4 = (Layout) mj2Var.d;
                                                    if (layout3 != null && layout4 != null) {
                                                        if (j > r2.length()) {
                                                            j = r2.length();
                                                        }
                                                        int lineForOffset4 = layout4.getLineForOffset(i14);
                                                        int lineForOffset5 = layout4.getLineForOffset(kqbVar.v);
                                                        int lineForOffset6 = layout4.getLineForOffset(j);
                                                        if (O || layout3 != layout4 || (lineForOffset6 != layout4.getLineForOffset(kqbVar.v) && lineForOffset6 == lineForOffset4)) {
                                                            kqbVar.z(j, i14, O, kqbVar.a0.b, f5, fqbVar);
                                                            hl.X3(kqbVar.C);
                                                            kqbVar.v();
                                                        } else if (-1 == layout4.getParagraphDirection(layout4.getLineForOffset(j)) || layout4.isRtlCharAt(j) || lineForOffset5 != lineForOffset4 || lineForOffset6 != lineForOffset4) {
                                                            kqbVar.v = j;
                                                            int i15 = kqbVar.u;
                                                            if (i15 > j) {
                                                                kqbVar.v = i15;
                                                                kqbVar.u = j;
                                                                kqbVar.j = true;
                                                            }
                                                            hl.X3(kqbVar.C);
                                                            kqbVar.v();
                                                        } else {
                                                            int i16 = j;
                                                            while (true) {
                                                                int i17 = i16 - 1;
                                                                if (i17 < 0 || !kqb.x(r2.charAt(i17))) {
                                                                    break;
                                                                }
                                                                i16--;
                                                            }
                                                            int abs3 = Math.abs(j - i14);
                                                            int abs4 = Math.abs(j - i16);
                                                            int i18 = j - 1;
                                                            boolean z6 = i18 > 0 && kqb.x(r2.charAt(i18));
                                                            if (kqbVar.y) {
                                                                kqbVar.y = i <= 0;
                                                            }
                                                            int i19 = kqbVar.v;
                                                            if (i19 > 0 && kqb.x(r2.charAt(i19 - 1))) {
                                                                z2 = true;
                                                            }
                                                            int i20 = kqbVar.v;
                                                            if ((j > i20 && abs3 <= abs4) || ((j < i20 && i > 0) || !z6 || (z2 && !kqbVar.y))) {
                                                                if (j <= i20 || !z6 || (z2 && !kqbVar.y)) {
                                                                    kqbVar.v = j;
                                                                    i14 = j;
                                                                } else {
                                                                    kqbVar.v = i14;
                                                                    kqbVar.y = true;
                                                                }
                                                                int i21 = kqbVar.u;
                                                                if (i21 > i14) {
                                                                    kqbVar.v = i21;
                                                                    kqbVar.u = i14;
                                                                    kqbVar.j = true;
                                                                }
                                                                hl.X3(kqbVar.C);
                                                                kqbVar.v();
                                                            }
                                                        }
                                                    }
                                                }
                                                kqbVar.E();
                                            }
                                        }
                                        kqbVar.T(kqbVar.b0);
                                    }
                                }
                                z = false;
                                if (z4) {
                                }
                                if (!kqbVar.N) {
                                }
                                kqbVar.O = z4;
                                if (z4) {
                                }
                                i4 = (int) (f + f2);
                                j = kqbVar.j(i5, i4, kqbVar.a, kqbVar.b, kqbVar.W, false);
                                if (j >= 0) {
                                }
                                kqbVar.T(kqbVar.b0);
                            }
                        }
                        return true;
                    }
                }
                return kqbVar.i;
            }
            kqbVar.u();
            if (kqbVar.i && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            kqbVar.i = false;
            kqbVar.R = false;
            kqbVar.k = false;
            if (kqbVar.w()) {
                kqbVar.C.invalidate();
                hl.r(qbbVar);
                hl.d3(qbbVar);
                kqbVar.S();
            }
            if (kqbVar.N) {
                kqbVar.N = false;
                hl.r(vpbVar);
            }
            return kqbVar.i;
        }
        return false;
    }
}
