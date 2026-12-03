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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jsb extends View {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    Path e;
    public final ArrayList f;
    public float h;
    public float n;
    public final /* synthetic */ ksb r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jsb(ksb ksbVar, Context context) {
        super(context);
        this.r = ksbVar;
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
        ksb ksbVar = this.r;
        if (ksbVar.w() && !ksbVar.i) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
                this.d = System.currentTimeMillis();
            } else if (action == 1 && System.currentTimeMillis() - this.d < 200 && xze.b((int) this.b, (int) this.c, (int) motionEvent.getX(), (int) motionEvent.getY()) < ksbVar.m) {
                ksbVar.J(motionEvent.getRawX(), motionEvent.getRawY());
                ksbVar.t();
                ksbVar.e(false);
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
        ksb ksbVar = this.r;
        if (!ksbVar.i0 || (viewGroup = ksbVar.F) == null) {
            return;
        }
        viewGroup.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [android.view.View, jsb] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ncb ncbVar;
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
        ksb ksbVar = this.r;
        ncb ncbVar2 = ksbVar.m0;
        OvershootInterpolator overshootInterpolator = ksbVar.c0;
        RectF rectF = ksbVar.S;
        RectF rectF2 = ksbVar.T;
        sk2 sk2Var = ksbVar.a0;
        if (ksbVar.w()) {
            int M = ol.M(22.0f);
            int i3 = ksbVar.x;
            ksbVar.M();
            fsb fsbVar = ksbVar.W;
            Paint paint = this.a;
            if (fsbVar != null) {
                canvas.save();
                int[] k = ksbVar.k();
                f = 2.0f;
                float f3 = k[1] + ksbVar.b;
                c = 1;
                float f4 = k[0] + ksbVar.a;
                canvas.translate(f4, f3);
                fsb fsbVar2 = ksbVar.W;
                f2 = 8.0f;
                s87 messageObject = fsbVar2 instanceof ld2 ? ((ld2) fsbVar2).getMessageObject() : null;
                if (messageObject == null || !messageObject.O3()) {
                    paint.setColor(ksbVar.s(wtb.mg));
                } else {
                    paint.setColor(ksbVar.s(wtb.Nc));
                }
                int length = ksbVar.r(ksbVar.W, false).length();
                int i4 = ksbVar.v;
                if (i4 >= 0 && i4 <= length) {
                    ksbVar.h(i4, sk2Var, false);
                    Layout layout = (Layout) sk2Var.d;
                    if (layout != null) {
                        boolean z3 = false;
                        int i5 = ksbVar.v - sk2Var.a;
                        int length2 = layout.getText().length();
                        if (i5 > length2) {
                            i5 = length2;
                        }
                        int lineForOffset = layout.getLineForOffset(i5);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i5);
                        ncbVar = ncbVar2;
                        int lineBottom = (int) (layout.getLineBottom(lineForOffset) + sk2Var.b);
                        float f5 = primaryHorizontal + sk2Var.c;
                        Rect rect = (Rect) sk2Var.e;
                        if (rect != null) {
                            f5 = rect.right - ksbVar.a;
                            lineBottom = rect.bottom - ksbVar.b;
                            isRtlCharAt2 = false;
                        } else {
                            isRtlCharAt2 = layout.isRtlCharAt(ksbVar.v);
                        }
                        float f6 = lineBottom;
                        float f7 = f3 + f6;
                        if (f7 <= ksbVar.d0 + i3 || f7 >= ksbVar.F.getMeasuredHeight()) {
                            i = i3;
                            rectF2.setEmpty();
                            z = z3;
                        } else if (isRtlCharAt2) {
                            i = i3;
                            canvas.save();
                            float f8 = M;
                            canvas.translate(f5 - f8, f6);
                            float interpolation = overshootInterpolator.getInterpolation(ksbVar.V);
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
                            rectF2.inset(-ol.M(8.0f), -ol.M(8.0f));
                            z = z3;
                        } else {
                            canvas.save();
                            canvas.translate(f5, f6);
                            float interpolation2 = overshootInterpolator.getInterpolation(ksbVar.V);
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
                            rectF2.inset(-ol.M(8.0f), -ol.M(8.0f));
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
                ncbVar = ncbVar2;
                i = i3;
                z = false;
                i2 = z ? 1 : 0;
                z2 = z;
                canvas.restore();
                r19 = z2;
            } else {
                ncbVar = ncbVar2;
                i = i3;
                c = 1;
                r19 = 0;
                f = 2.0f;
                f2 = 8.0f;
                i2 = 0;
            }
            ksbVar.N();
            if (ksbVar.W != null) {
                canvas.save();
                int[] k2 = ksbVar.k();
                float f14 = k2[c] + ksbVar.b;
                float f15 = k2[r19] + ksbVar.a;
                canvas.translate(f15, f14);
                boolean z4 = r19;
                int length3 = ksbVar.r(ksbVar.W, z4).length();
                int i6 = ksbVar.u;
                if (i6 >= 0 && i6 <= length3) {
                    ksbVar.h(i6, sk2Var, z4);
                    Layout layout2 = (Layout) sk2Var.d;
                    if (layout2 != null) {
                        int i7 = ksbVar.u - sk2Var.a;
                        int lineForOffset2 = layout2.getLineForOffset(i7);
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(i7);
                        int lineBottom2 = (int) (layout2.getLineBottom(lineForOffset2) + sk2Var.b);
                        float f16 = primaryHorizontal2 + sk2Var.c;
                        Rect rect2 = (Rect) sk2Var.e;
                        if (rect2 != null) {
                            f16 = rect2.left - ksbVar.a;
                            lineBottom2 = rect2.bottom - ksbVar.b;
                            isRtlCharAt = false;
                        } else {
                            isRtlCharAt = layout2.isRtlCharAt(ksbVar.u);
                        }
                        float f17 = lineBottom2;
                        float f18 = f14 + f17;
                        if (f18 <= i + ksbVar.d0 || f18 >= ksbVar.F.getMeasuredHeight()) {
                            if (f18 > 0.0f && f18 - ksbVar.l() < ksbVar.F.getMeasuredHeight()) {
                                i2++;
                            }
                            rectF.setEmpty();
                        } else if (isRtlCharAt) {
                            canvas.save();
                            canvas.translate(f16, f17);
                            float interpolation3 = overshootInterpolator.getInterpolation(ksbVar.V);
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
                            rectF.inset(-ol.M(f2), -ol.M(f2));
                        } else {
                            canvas.save();
                            float f22 = M;
                            canvas.translate(f16 - f22, f17);
                            float interpolation4 = overshootInterpolator.getInterpolation(ksbVar.V);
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
                            rectF.inset(-ol.M(f2), -ol.M(f2));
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
            if (i2 != 0 && ksbVar.i) {
                if (!ksbVar.j) {
                    ksbVar.M();
                }
                ksbVar.T(ksbVar.b0);
                if (ksbVar.I != ksbVar.H || ksbVar.L != ksbVar.K) {
                    invalidate();
                }
            }
            if (!ksbVar.Q) {
                ol.r(ncbVar);
                ol.d3(ncbVar);
            }
            tn4 tn4Var = ksbVar.Y;
            if (tn4Var != null) {
                tn4Var.invalidateContentRect();
                tn4 tn4Var2 = ksbVar.Y;
                if (tn4Var2 != null) {
                    tn4Var2.c();
                }
            }
            if (ksbVar.k) {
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
        ksb ksbVar = this.r;
        ncb ncbVar = ksbVar.m0;
        vrb vrbVar = ksbVar.e0;
        sk2 sk2Var = ksbVar.a0;
        boolean z2 = false;
        if (ksbVar.w()) {
            if (motionEvent.getPointerCount() > 1) {
                return ksbVar.i;
            }
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int i = ksbVar.b0 - x;
            ksbVar.b0 = x;
            int action = motionEvent.getAction();
            if (action == 0) {
                if (!ksbVar.i) {
                    float f3 = x;
                    float f4 = y;
                    if (ksbVar.S.contains(f3, f4)) {
                        ksbVar.N();
                        if (ksbVar.W != null) {
                            ksbVar.i = true;
                            ksbVar.j = true;
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A = ksbVar.A(ksbVar.u);
                            float l = ksbVar.l() / 2;
                            int[] k = ksbVar.k();
                            if (ksbVar.h0) {
                                ksbVar.f = ((A[0] + ksbVar.a) + k[0]) - x;
                            } else {
                                ksbVar.f = 0.0f;
                            }
                            ksbVar.g = (((A[1] + ksbVar.b) + k[1]) - y) - l;
                            ksbVar.t();
                            ksbVar.C.invalidate();
                            return true;
                        }
                    } else {
                        if (!ksbVar.T.contains(f3, f4)) {
                            ksbVar.i = false;
                            ksbVar.e = true;
                            return ksbVar.i;
                        }
                        ksbVar.M();
                        if (ksbVar.W != null) {
                            ksbVar.i = true;
                            ksbVar.j = false;
                            ViewParent parent3 = getParent();
                            if (parent3 != null) {
                                parent3.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A2 = ksbVar.A(ksbVar.v);
                            float l2 = ksbVar.l() / 2;
                            int[] k2 = ksbVar.k();
                            ksbVar.f = ((A2[0] + ksbVar.a) + k2[0]) - x;
                            ksbVar.g = (((A2[1] + ksbVar.b) + k2[1]) - y) - l2;
                            ksbVar.T(ksbVar.b0);
                            ksbVar.t();
                            ksbVar.C.invalidate();
                            return true;
                        }
                    }
                }
                return true;
            }
            if (action != 1) {
                if (action == 2) {
                    if (ksbVar.i) {
                        if (ksbVar.j) {
                            ksbVar.N();
                        } else {
                            ksbVar.M();
                        }
                        if (ksbVar.W == null) {
                            return ksbVar.i;
                        }
                        int i2 = (int) (x + ksbVar.f);
                        int i3 = (int) (y + ksbVar.g);
                        boolean O = ksbVar.O(i2, i3);
                        if (ksbVar.W != null) {
                            if (ksbVar.j) {
                                ksbVar.h(ksbVar.u, sk2Var, false);
                            } else {
                                ksbVar.h(ksbVar.v, sk2Var, false);
                            }
                            if (((Layout) sk2Var.d) != null) {
                                float f5 = sk2Var.b;
                                fsb fsbVar = ksbVar.W;
                                int[] k3 = ksbVar.k();
                                int i4 = i3 - k3[1];
                                int i5 = i2 - k3[0];
                                boolean z3 = ksbVar.E != null;
                                boolean z4 = z3 && y - ksbVar.m > ksbVar.F.getMeasuredHeight() - ksbVar.n() && (ksbVar.j0 || ksbVar.Z || ksbVar.W.getBottom() > ksbVar.F.getMeasuredHeight() - ksbVar.n());
                                if (z3) {
                                    if (y < ksbVar.o() + ((View) ksbVar.F.getParent()).getTop() && (ksbVar.Z || ksbVar.W.getTop() < ksbVar.o())) {
                                        z = true;
                                        if (!z4 || z) {
                                            if (!ksbVar.N) {
                                                ksbVar.N = true;
                                                ol.d3(vrbVar);
                                            }
                                            ksbVar.O = z4;
                                            if (z4) {
                                                f = -ksbVar.W.getTop();
                                                f2 = ksbVar.g;
                                            } else {
                                                f = ksbVar.F.getMeasuredHeight() - ksbVar.W.getTop();
                                                f2 = ksbVar.g;
                                            }
                                            i4 = (int) (f + f2);
                                        } else if (ksbVar.N) {
                                            ksbVar.N = false;
                                            ol.r(vrbVar);
                                        }
                                        j = ksbVar.j(i5, i4, ksbVar.a, ksbVar.b, ksbVar.W, false);
                                        if (j >= 0) {
                                            if (ksbVar.R) {
                                                if (!O) {
                                                    if (j < ksbVar.u) {
                                                        ksbVar.R = false;
                                                        ksbVar.j = true;
                                                        ksbVar.t();
                                                    } else if (j > ksbVar.v) {
                                                        ksbVar.R = false;
                                                        ksbVar.j = false;
                                                        ksbVar.t();
                                                    }
                                                }
                                            }
                                            if (ksbVar.j) {
                                                if (ksbVar.u != j && ksbVar.b(j)) {
                                                    CharSequence r = ksbVar.r(ksbVar.W, false);
                                                    ksbVar.h(j, sk2Var, false);
                                                    Layout layout = (Layout) sk2Var.d;
                                                    ksbVar.h(ksbVar.u, sk2Var, false);
                                                    Layout layout2 = (Layout) sk2Var.d;
                                                    if (layout != null && layout2 != null) {
                                                        int i6 = j;
                                                        while (true) {
                                                            int i7 = i6 - 1;
                                                            if (i7 < 0 || !ksb.x(r.charAt(i7))) {
                                                                break;
                                                            }
                                                            i6--;
                                                        }
                                                        int lineForOffset = layout2.getLineForOffset(i6);
                                                        int lineForOffset2 = layout2.getLineForOffset(ksbVar.u);
                                                        int lineForOffset3 = layout2.getLineForOffset(j);
                                                        if (O || layout != layout2 || (lineForOffset3 != layout2.getLineForOffset(ksbVar.u) && lineForOffset3 == lineForOffset)) {
                                                            ksbVar.z(j, i6, O, ksbVar.a0.b, f5, fsbVar);
                                                            ol.X3(ksbVar.C);
                                                            ksbVar.v();
                                                        } else if (-1 == layout2.getParagraphDirection(layout2.getLineForOffset(j)) || layout2.isRtlCharAt(j) || lineForOffset != lineForOffset2 || lineForOffset3 != lineForOffset) {
                                                            ksbVar.u = j;
                                                            int i8 = ksbVar.v;
                                                            if (j > i8) {
                                                                ksbVar.v = j;
                                                                ksbVar.u = i8;
                                                                ksbVar.j = false;
                                                            }
                                                            ol.X3(ksbVar.C);
                                                            ksbVar.v();
                                                        } else {
                                                            int i9 = j;
                                                            while (true) {
                                                                int i10 = i9 + 1;
                                                                if (i10 >= r.length() || !ksb.x(r.charAt(i10))) {
                                                                    break;
                                                                }
                                                                i9 = i10;
                                                            }
                                                            int abs = Math.abs(j - i6);
                                                            int abs2 = Math.abs(j - i9);
                                                            if (ksbVar.y) {
                                                                ksbVar.y = i >= 0;
                                                            }
                                                            int i11 = j - 1;
                                                            boolean z5 = i11 > 0 && ksb.x(r.charAt(i11));
                                                            if (j >= r.length()) {
                                                                j = r.length();
                                                                charAt = '\n';
                                                            } else {
                                                                charAt = r.charAt(j);
                                                            }
                                                            if (ksbVar.u >= r.length()) {
                                                                ksbVar.u = r.length();
                                                                charAt2 = '\n';
                                                            } else {
                                                                charAt2 = r.charAt(ksbVar.u);
                                                            }
                                                            int i12 = ksbVar.u;
                                                            if ((j < i12 && abs < abs2) || ((j > i12 && i < 0) || !ksb.x(charAt) || ((ksb.x(charAt2) && !ksbVar.y) || j == 0 || !z5 || charAt2 == '\n'))) {
                                                                if (!ksbVar.y || j != 1) {
                                                                    if (j >= ksbVar.u || !ksb.x(charAt) || ((ksb.x(charAt2) && !ksbVar.y) || charAt2 == '\n')) {
                                                                        ksbVar.u = j;
                                                                        i6 = j;
                                                                    } else {
                                                                        ksbVar.u = i6;
                                                                        ksbVar.y = true;
                                                                    }
                                                                    int i13 = ksbVar.v;
                                                                    if (i6 > i13) {
                                                                        ksbVar.v = i6;
                                                                        ksbVar.u = i13;
                                                                        ksbVar.j = false;
                                                                    }
                                                                    ol.X3(ksbVar.C);
                                                                    ksbVar.v();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                ksbVar.E();
                                            } else {
                                                if (j != ksbVar.v && ksbVar.b(j)) {
                                                    CharSequence r2 = ksbVar.r(ksbVar.W, false);
                                                    int i14 = j;
                                                    while (i14 < r2.length() && ksb.x(r2.charAt(i14))) {
                                                        i14++;
                                                    }
                                                    ksbVar.h(j, sk2Var, false);
                                                    Layout layout3 = (Layout) sk2Var.d;
                                                    ksbVar.h(ksbVar.v, sk2Var, false);
                                                    Layout layout4 = (Layout) sk2Var.d;
                                                    if (layout3 != null && layout4 != null) {
                                                        if (j > r2.length()) {
                                                            j = r2.length();
                                                        }
                                                        int lineForOffset4 = layout4.getLineForOffset(i14);
                                                        int lineForOffset5 = layout4.getLineForOffset(ksbVar.v);
                                                        int lineForOffset6 = layout4.getLineForOffset(j);
                                                        if (O || layout3 != layout4 || (lineForOffset6 != layout4.getLineForOffset(ksbVar.v) && lineForOffset6 == lineForOffset4)) {
                                                            ksbVar.z(j, i14, O, ksbVar.a0.b, f5, fsbVar);
                                                            ol.X3(ksbVar.C);
                                                            ksbVar.v();
                                                        } else if (-1 == layout4.getParagraphDirection(layout4.getLineForOffset(j)) || layout4.isRtlCharAt(j) || lineForOffset5 != lineForOffset4 || lineForOffset6 != lineForOffset4) {
                                                            ksbVar.v = j;
                                                            int i15 = ksbVar.u;
                                                            if (i15 > j) {
                                                                ksbVar.v = i15;
                                                                ksbVar.u = j;
                                                                ksbVar.j = true;
                                                            }
                                                            ol.X3(ksbVar.C);
                                                            ksbVar.v();
                                                        } else {
                                                            int i16 = j;
                                                            while (true) {
                                                                int i17 = i16 - 1;
                                                                if (i17 < 0 || !ksb.x(r2.charAt(i17))) {
                                                                    break;
                                                                }
                                                                i16--;
                                                            }
                                                            int abs3 = Math.abs(j - i14);
                                                            int abs4 = Math.abs(j - i16);
                                                            int i18 = j - 1;
                                                            boolean z6 = i18 > 0 && ksb.x(r2.charAt(i18));
                                                            if (ksbVar.y) {
                                                                ksbVar.y = i <= 0;
                                                            }
                                                            int i19 = ksbVar.v;
                                                            if (i19 > 0 && ksb.x(r2.charAt(i19 - 1))) {
                                                                z2 = true;
                                                            }
                                                            int i20 = ksbVar.v;
                                                            if ((j > i20 && abs3 <= abs4) || ((j < i20 && i > 0) || !z6 || (z2 && !ksbVar.y))) {
                                                                if (j <= i20 || !z6 || (z2 && !ksbVar.y)) {
                                                                    ksbVar.v = j;
                                                                    i14 = j;
                                                                } else {
                                                                    ksbVar.v = i14;
                                                                    ksbVar.y = true;
                                                                }
                                                                int i21 = ksbVar.u;
                                                                if (i21 > i14) {
                                                                    ksbVar.v = i21;
                                                                    ksbVar.u = i14;
                                                                    ksbVar.j = true;
                                                                }
                                                                ol.X3(ksbVar.C);
                                                                ksbVar.v();
                                                            }
                                                        }
                                                    }
                                                }
                                                ksbVar.E();
                                            }
                                        }
                                        ksbVar.T(ksbVar.b0);
                                    }
                                }
                                z = false;
                                if (z4) {
                                }
                                if (!ksbVar.N) {
                                }
                                ksbVar.O = z4;
                                if (z4) {
                                }
                                i4 = (int) (f + f2);
                                j = ksbVar.j(i5, i4, ksbVar.a, ksbVar.b, ksbVar.W, false);
                                if (j >= 0) {
                                }
                                ksbVar.T(ksbVar.b0);
                            }
                        }
                        return true;
                    }
                }
                return ksbVar.i;
            }
            ksbVar.u();
            if (ksbVar.i && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            ksbVar.i = false;
            ksbVar.R = false;
            ksbVar.k = false;
            if (ksbVar.w()) {
                ksbVar.C.invalidate();
                ol.r(ncbVar);
                ol.d3(ncbVar);
                ksbVar.S();
            }
            if (ksbVar.N) {
                ksbVar.N = false;
                ol.r(vrbVar);
            }
            return ksbVar.i;
        }
        return false;
    }
}
