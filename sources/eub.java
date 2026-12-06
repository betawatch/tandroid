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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class eub extends View {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    Path e;
    public final ArrayList f;
    public float h;
    public float n;
    public final /* synthetic */ fub r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eub(fub fubVar, Context context) {
        super(context);
        this.r = fubVar;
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
        fub fubVar = this.r;
        if (fubVar.w() && !fubVar.i) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
                this.d = System.currentTimeMillis();
            } else if (action == 1 && System.currentTimeMillis() - this.d < 200 && s1f.b((int) this.b, (int) this.c, (int) motionEvent.getX(), (int) motionEvent.getY()) < fubVar.m) {
                fubVar.J(motionEvent.getRawX(), motionEvent.getRawY());
                fubVar.t();
                fubVar.e(false);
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
        fub fubVar = this.r;
        if (!fubVar.i0 || (viewGroup = fubVar.F) == null) {
            return;
        }
        viewGroup.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [android.view.View, eub] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        rcb rcbVar;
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
        fub fubVar = this.r;
        rcb rcbVar2 = fubVar.m0;
        OvershootInterpolator overshootInterpolator = fubVar.c0;
        RectF rectF = fubVar.S;
        RectF rectF2 = fubVar.T;
        xk2 xk2Var = fubVar.a0;
        if (fubVar.w()) {
            int M = ul.M(22.0f);
            int i3 = fubVar.x;
            fubVar.M();
            aub aubVar = fubVar.W;
            Paint paint = this.a;
            if (aubVar != null) {
                canvas.save();
                int[] k = fubVar.k();
                f = 2.0f;
                float f3 = k[1] + fubVar.b;
                c = 1;
                float f4 = k[0] + fubVar.a;
                canvas.translate(f4, f3);
                aub aubVar2 = fubVar.W;
                f2 = 8.0f;
                k97 messageObject = aubVar2 instanceof qd2 ? ((qd2) aubVar2).getMessageObject() : null;
                if (messageObject == null || !messageObject.P3()) {
                    paint.setColor(fubVar.s(svb.mg));
                } else {
                    paint.setColor(fubVar.s(svb.Nc));
                }
                int length = fubVar.r(fubVar.W, false).length();
                int i4 = fubVar.v;
                if (i4 >= 0 && i4 <= length) {
                    fubVar.h(i4, xk2Var, false);
                    Layout layout = (Layout) xk2Var.d;
                    if (layout != null) {
                        boolean z3 = false;
                        int i5 = fubVar.v - xk2Var.a;
                        int length2 = layout.getText().length();
                        if (i5 > length2) {
                            i5 = length2;
                        }
                        int lineForOffset = layout.getLineForOffset(i5);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i5);
                        rcbVar = rcbVar2;
                        int lineBottom = (int) (layout.getLineBottom(lineForOffset) + xk2Var.b);
                        float f5 = primaryHorizontal + xk2Var.c;
                        Rect rect = (Rect) xk2Var.e;
                        if (rect != null) {
                            f5 = rect.right - fubVar.a;
                            lineBottom = rect.bottom - fubVar.b;
                            isRtlCharAt2 = false;
                        } else {
                            isRtlCharAt2 = layout.isRtlCharAt(fubVar.v);
                        }
                        float f6 = lineBottom;
                        float f7 = f3 + f6;
                        if (f7 <= fubVar.d0 + i3 || f7 >= fubVar.F.getMeasuredHeight()) {
                            i = i3;
                            rectF2.setEmpty();
                            z = z3;
                        } else if (isRtlCharAt2) {
                            i = i3;
                            canvas.save();
                            float f8 = M;
                            canvas.translate(f5 - f8, f6);
                            float interpolation = overshootInterpolator.getInterpolation(fubVar.V);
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
                            rectF2.inset(-ul.M(8.0f), -ul.M(8.0f));
                            z = z3;
                        } else {
                            canvas.save();
                            canvas.translate(f5, f6);
                            float interpolation2 = overshootInterpolator.getInterpolation(fubVar.V);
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
                            rectF2.inset(-ul.M(8.0f), -ul.M(8.0f));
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
                rcbVar = rcbVar2;
                i = i3;
                z = false;
                i2 = z ? 1 : 0;
                z2 = z;
                canvas.restore();
                r19 = z2;
            } else {
                rcbVar = rcbVar2;
                i = i3;
                c = 1;
                r19 = 0;
                f = 2.0f;
                f2 = 8.0f;
                i2 = 0;
            }
            fubVar.N();
            if (fubVar.W != null) {
                canvas.save();
                int[] k2 = fubVar.k();
                float f14 = k2[c] + fubVar.b;
                float f15 = k2[r19] + fubVar.a;
                canvas.translate(f15, f14);
                boolean z4 = r19;
                int length3 = fubVar.r(fubVar.W, z4).length();
                int i6 = fubVar.u;
                if (i6 >= 0 && i6 <= length3) {
                    fubVar.h(i6, xk2Var, z4);
                    Layout layout2 = (Layout) xk2Var.d;
                    if (layout2 != null) {
                        int i7 = fubVar.u - xk2Var.a;
                        int lineForOffset2 = layout2.getLineForOffset(i7);
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(i7);
                        int lineBottom2 = (int) (layout2.getLineBottom(lineForOffset2) + xk2Var.b);
                        float f16 = primaryHorizontal2 + xk2Var.c;
                        Rect rect2 = (Rect) xk2Var.e;
                        if (rect2 != null) {
                            f16 = rect2.left - fubVar.a;
                            lineBottom2 = rect2.bottom - fubVar.b;
                            isRtlCharAt = false;
                        } else {
                            isRtlCharAt = layout2.isRtlCharAt(fubVar.u);
                        }
                        float f17 = lineBottom2;
                        float f18 = f14 + f17;
                        if (f18 <= i + fubVar.d0 || f18 >= fubVar.F.getMeasuredHeight()) {
                            if (f18 > 0.0f && f18 - fubVar.l() < fubVar.F.getMeasuredHeight()) {
                                i2++;
                            }
                            rectF.setEmpty();
                        } else if (isRtlCharAt) {
                            canvas.save();
                            canvas.translate(f16, f17);
                            float interpolation3 = overshootInterpolator.getInterpolation(fubVar.V);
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
                            rectF.inset(-ul.M(f2), -ul.M(f2));
                        } else {
                            canvas.save();
                            float f22 = M;
                            canvas.translate(f16 - f22, f17);
                            float interpolation4 = overshootInterpolator.getInterpolation(fubVar.V);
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
                            rectF.inset(-ul.M(f2), -ul.M(f2));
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
            if (i2 != 0 && fubVar.i) {
                if (!fubVar.j) {
                    fubVar.M();
                }
                fubVar.T(fubVar.b0);
                if (fubVar.I != fubVar.H || fubVar.L != fubVar.K) {
                    invalidate();
                }
            }
            if (!fubVar.Q) {
                ul.r(rcbVar);
                ul.e3(rcbVar);
            }
            fo4 fo4Var = fubVar.Y;
            if (fo4Var != null) {
                fo4Var.invalidateContentRect();
                fo4 fo4Var2 = fubVar.Y;
                if (fo4Var2 != null) {
                    fo4Var2.c();
                }
            }
            if (fubVar.k) {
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
        fub fubVar = this.r;
        rcb rcbVar = fubVar.m0;
        qtb qtbVar = fubVar.e0;
        xk2 xk2Var = fubVar.a0;
        boolean z2 = false;
        if (fubVar.w()) {
            if (motionEvent.getPointerCount() > 1) {
                return fubVar.i;
            }
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int i = fubVar.b0 - x;
            fubVar.b0 = x;
            int action = motionEvent.getAction();
            if (action == 0) {
                if (!fubVar.i) {
                    float f3 = x;
                    float f4 = y;
                    if (fubVar.S.contains(f3, f4)) {
                        fubVar.N();
                        if (fubVar.W != null) {
                            fubVar.i = true;
                            fubVar.j = true;
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A = fubVar.A(fubVar.u);
                            float l = fubVar.l() / 2;
                            int[] k = fubVar.k();
                            if (fubVar.h0) {
                                fubVar.f = ((A[0] + fubVar.a) + k[0]) - x;
                            } else {
                                fubVar.f = 0.0f;
                            }
                            fubVar.g = (((A[1] + fubVar.b) + k[1]) - y) - l;
                            fubVar.t();
                            fubVar.C.invalidate();
                            return true;
                        }
                    } else {
                        if (!fubVar.T.contains(f3, f4)) {
                            fubVar.i = false;
                            fubVar.e = true;
                            return fubVar.i;
                        }
                        fubVar.M();
                        if (fubVar.W != null) {
                            fubVar.i = true;
                            fubVar.j = false;
                            ViewParent parent3 = getParent();
                            if (parent3 != null) {
                                parent3.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A2 = fubVar.A(fubVar.v);
                            float l2 = fubVar.l() / 2;
                            int[] k2 = fubVar.k();
                            fubVar.f = ((A2[0] + fubVar.a) + k2[0]) - x;
                            fubVar.g = (((A2[1] + fubVar.b) + k2[1]) - y) - l2;
                            fubVar.T(fubVar.b0);
                            fubVar.t();
                            fubVar.C.invalidate();
                            return true;
                        }
                    }
                }
                return true;
            }
            if (action != 1) {
                if (action == 2) {
                    if (fubVar.i) {
                        if (fubVar.j) {
                            fubVar.N();
                        } else {
                            fubVar.M();
                        }
                        if (fubVar.W == null) {
                            return fubVar.i;
                        }
                        int i2 = (int) (x + fubVar.f);
                        int i3 = (int) (y + fubVar.g);
                        boolean O = fubVar.O(i2, i3);
                        if (fubVar.W != null) {
                            if (fubVar.j) {
                                fubVar.h(fubVar.u, xk2Var, false);
                            } else {
                                fubVar.h(fubVar.v, xk2Var, false);
                            }
                            if (((Layout) xk2Var.d) != null) {
                                float f5 = xk2Var.b;
                                aub aubVar = fubVar.W;
                                int[] k3 = fubVar.k();
                                int i4 = i3 - k3[1];
                                int i5 = i2 - k3[0];
                                boolean z3 = fubVar.E != null;
                                boolean z4 = z3 && y - fubVar.m > fubVar.F.getMeasuredHeight() - fubVar.n() && (fubVar.j0 || fubVar.Z || fubVar.W.getBottom() > fubVar.F.getMeasuredHeight() - fubVar.n());
                                if (z3) {
                                    if (y < fubVar.o() + ((View) fubVar.F.getParent()).getTop() && (fubVar.Z || fubVar.W.getTop() < fubVar.o())) {
                                        z = true;
                                        if (!z4 || z) {
                                            if (!fubVar.N) {
                                                fubVar.N = true;
                                                ul.e3(qtbVar);
                                            }
                                            fubVar.O = z4;
                                            if (z4) {
                                                f = -fubVar.W.getTop();
                                                f2 = fubVar.g;
                                            } else {
                                                f = fubVar.F.getMeasuredHeight() - fubVar.W.getTop();
                                                f2 = fubVar.g;
                                            }
                                            i4 = (int) (f + f2);
                                        } else if (fubVar.N) {
                                            fubVar.N = false;
                                            ul.r(qtbVar);
                                        }
                                        j = fubVar.j(i5, i4, fubVar.a, fubVar.b, fubVar.W, false);
                                        if (j >= 0) {
                                            if (fubVar.R) {
                                                if (!O) {
                                                    if (j < fubVar.u) {
                                                        fubVar.R = false;
                                                        fubVar.j = true;
                                                        fubVar.t();
                                                    } else if (j > fubVar.v) {
                                                        fubVar.R = false;
                                                        fubVar.j = false;
                                                        fubVar.t();
                                                    }
                                                }
                                            }
                                            if (fubVar.j) {
                                                if (fubVar.u != j && fubVar.b(j)) {
                                                    CharSequence r = fubVar.r(fubVar.W, false);
                                                    fubVar.h(j, xk2Var, false);
                                                    Layout layout = (Layout) xk2Var.d;
                                                    fubVar.h(fubVar.u, xk2Var, false);
                                                    Layout layout2 = (Layout) xk2Var.d;
                                                    if (layout != null && layout2 != null) {
                                                        int i6 = j;
                                                        while (true) {
                                                            int i7 = i6 - 1;
                                                            if (i7 < 0 || !fub.x(r.charAt(i7))) {
                                                                break;
                                                            }
                                                            i6--;
                                                        }
                                                        int lineForOffset = layout2.getLineForOffset(i6);
                                                        int lineForOffset2 = layout2.getLineForOffset(fubVar.u);
                                                        int lineForOffset3 = layout2.getLineForOffset(j);
                                                        if (O || layout != layout2 || (lineForOffset3 != layout2.getLineForOffset(fubVar.u) && lineForOffset3 == lineForOffset)) {
                                                            fubVar.z(j, i6, O, fubVar.a0.b, f5, aubVar);
                                                            ul.Y3(fubVar.C);
                                                            fubVar.v();
                                                        } else if (-1 == layout2.getParagraphDirection(layout2.getLineForOffset(j)) || layout2.isRtlCharAt(j) || lineForOffset != lineForOffset2 || lineForOffset3 != lineForOffset) {
                                                            fubVar.u = j;
                                                            int i8 = fubVar.v;
                                                            if (j > i8) {
                                                                fubVar.v = j;
                                                                fubVar.u = i8;
                                                                fubVar.j = false;
                                                            }
                                                            ul.Y3(fubVar.C);
                                                            fubVar.v();
                                                        } else {
                                                            int i9 = j;
                                                            while (true) {
                                                                int i10 = i9 + 1;
                                                                if (i10 >= r.length() || !fub.x(r.charAt(i10))) {
                                                                    break;
                                                                }
                                                                i9 = i10;
                                                            }
                                                            int abs = Math.abs(j - i6);
                                                            int abs2 = Math.abs(j - i9);
                                                            if (fubVar.y) {
                                                                fubVar.y = i >= 0;
                                                            }
                                                            int i11 = j - 1;
                                                            boolean z5 = i11 > 0 && fub.x(r.charAt(i11));
                                                            if (j >= r.length()) {
                                                                j = r.length();
                                                                charAt = '\n';
                                                            } else {
                                                                charAt = r.charAt(j);
                                                            }
                                                            if (fubVar.u >= r.length()) {
                                                                fubVar.u = r.length();
                                                                charAt2 = '\n';
                                                            } else {
                                                                charAt2 = r.charAt(fubVar.u);
                                                            }
                                                            int i12 = fubVar.u;
                                                            if ((j < i12 && abs < abs2) || ((j > i12 && i < 0) || !fub.x(charAt) || ((fub.x(charAt2) && !fubVar.y) || j == 0 || !z5 || charAt2 == '\n'))) {
                                                                if (!fubVar.y || j != 1) {
                                                                    if (j >= fubVar.u || !fub.x(charAt) || ((fub.x(charAt2) && !fubVar.y) || charAt2 == '\n')) {
                                                                        fubVar.u = j;
                                                                        i6 = j;
                                                                    } else {
                                                                        fubVar.u = i6;
                                                                        fubVar.y = true;
                                                                    }
                                                                    int i13 = fubVar.v;
                                                                    if (i6 > i13) {
                                                                        fubVar.v = i6;
                                                                        fubVar.u = i13;
                                                                        fubVar.j = false;
                                                                    }
                                                                    ul.Y3(fubVar.C);
                                                                    fubVar.v();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                fubVar.E();
                                            } else {
                                                if (j != fubVar.v && fubVar.b(j)) {
                                                    CharSequence r2 = fubVar.r(fubVar.W, false);
                                                    int i14 = j;
                                                    while (i14 < r2.length() && fub.x(r2.charAt(i14))) {
                                                        i14++;
                                                    }
                                                    fubVar.h(j, xk2Var, false);
                                                    Layout layout3 = (Layout) xk2Var.d;
                                                    fubVar.h(fubVar.v, xk2Var, false);
                                                    Layout layout4 = (Layout) xk2Var.d;
                                                    if (layout3 != null && layout4 != null) {
                                                        if (j > r2.length()) {
                                                            j = r2.length();
                                                        }
                                                        int lineForOffset4 = layout4.getLineForOffset(i14);
                                                        int lineForOffset5 = layout4.getLineForOffset(fubVar.v);
                                                        int lineForOffset6 = layout4.getLineForOffset(j);
                                                        if (O || layout3 != layout4 || (lineForOffset6 != layout4.getLineForOffset(fubVar.v) && lineForOffset6 == lineForOffset4)) {
                                                            fubVar.z(j, i14, O, fubVar.a0.b, f5, aubVar);
                                                            ul.Y3(fubVar.C);
                                                            fubVar.v();
                                                        } else if (-1 == layout4.getParagraphDirection(layout4.getLineForOffset(j)) || layout4.isRtlCharAt(j) || lineForOffset5 != lineForOffset4 || lineForOffset6 != lineForOffset4) {
                                                            fubVar.v = j;
                                                            int i15 = fubVar.u;
                                                            if (i15 > j) {
                                                                fubVar.v = i15;
                                                                fubVar.u = j;
                                                                fubVar.j = true;
                                                            }
                                                            ul.Y3(fubVar.C);
                                                            fubVar.v();
                                                        } else {
                                                            int i16 = j;
                                                            while (true) {
                                                                int i17 = i16 - 1;
                                                                if (i17 < 0 || !fub.x(r2.charAt(i17))) {
                                                                    break;
                                                                }
                                                                i16--;
                                                            }
                                                            int abs3 = Math.abs(j - i14);
                                                            int abs4 = Math.abs(j - i16);
                                                            int i18 = j - 1;
                                                            boolean z6 = i18 > 0 && fub.x(r2.charAt(i18));
                                                            if (fubVar.y) {
                                                                fubVar.y = i <= 0;
                                                            }
                                                            int i19 = fubVar.v;
                                                            if (i19 > 0 && fub.x(r2.charAt(i19 - 1))) {
                                                                z2 = true;
                                                            }
                                                            int i20 = fubVar.v;
                                                            if ((j > i20 && abs3 <= abs4) || ((j < i20 && i > 0) || !z6 || (z2 && !fubVar.y))) {
                                                                if (j <= i20 || !z6 || (z2 && !fubVar.y)) {
                                                                    fubVar.v = j;
                                                                    i14 = j;
                                                                } else {
                                                                    fubVar.v = i14;
                                                                    fubVar.y = true;
                                                                }
                                                                int i21 = fubVar.u;
                                                                if (i21 > i14) {
                                                                    fubVar.v = i21;
                                                                    fubVar.u = i14;
                                                                    fubVar.j = true;
                                                                }
                                                                ul.Y3(fubVar.C);
                                                                fubVar.v();
                                                            }
                                                        }
                                                    }
                                                }
                                                fubVar.E();
                                            }
                                        }
                                        fubVar.T(fubVar.b0);
                                    }
                                }
                                z = false;
                                if (z4) {
                                }
                                if (!fubVar.N) {
                                }
                                fubVar.O = z4;
                                if (z4) {
                                }
                                i4 = (int) (f + f2);
                                j = fubVar.j(i5, i4, fubVar.a, fubVar.b, fubVar.W, false);
                                if (j >= 0) {
                                }
                                fubVar.T(fubVar.b0);
                            }
                        }
                        return true;
                    }
                }
                return fubVar.i;
            }
            fubVar.u();
            if (fubVar.i && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            fubVar.i = false;
            fubVar.R = false;
            fubVar.k = false;
            if (fubVar.w()) {
                fubVar.C.invalidate();
                ul.r(rcbVar);
                ul.e3(rcbVar);
                fubVar.S();
            }
            if (fubVar.N) {
                fubVar.N = false;
                ul.r(qtbVar);
            }
            return fubVar.i;
        }
        return false;
    }
}
