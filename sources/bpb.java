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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bpb extends View {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    Path e;
    public final ArrayList f;
    public float h;
    public float n;
    public final /* synthetic */ cpb r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bpb(cpb cpbVar, Context context) {
        super(context);
        this.r = cpbVar;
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
        cpb cpbVar = this.r;
        if (cpbVar.w() && !cpbVar.i) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
                this.d = System.currentTimeMillis();
            } else if (action == 1 && System.currentTimeMillis() - this.d < 200 && awe.b((int) this.b, (int) this.c, (int) motionEvent.getX(), (int) motionEvent.getY()) < cpbVar.m) {
                cpbVar.J(motionEvent.getRawX(), motionEvent.getRawY());
                cpbVar.t();
                cpbVar.e(false);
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
        cpb cpbVar = this.r;
        if (!cpbVar.i0 || (viewGroup = cpbVar.F) == null) {
            return;
        }
        viewGroup.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [android.view.View, bpb] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ibb ibbVar;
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
        cpb cpbVar = this.r;
        ibb ibbVar2 = cpbVar.m0;
        OvershootInterpolator overshootInterpolator = cpbVar.c0;
        RectF rectF = cpbVar.S;
        RectF rectF2 = cpbVar.T;
        lj2 lj2Var = cpbVar.a0;
        if (cpbVar.w()) {
            int M = gl.M(22.0f);
            int i3 = cpbVar.x;
            cpbVar.M();
            xob xobVar = cpbVar.W;
            Paint paint = this.a;
            if (xobVar != null) {
                canvas.save();
                int[] k = cpbVar.k();
                f = 2.0f;
                float f3 = k[1] + cpbVar.b;
                c = 1;
                float f4 = k[0] + cpbVar.a;
                canvas.translate(f4, f3);
                xob xobVar2 = cpbVar.W;
                f2 = 8.0f;
                y57 messageObject = xobVar2 instanceof ec2 ? ((ec2) xobVar2).getMessageObject() : null;
                if (messageObject == null || !messageObject.O3()) {
                    paint.setColor(cpbVar.s(pqb.mg));
                } else {
                    paint.setColor(cpbVar.s(pqb.Nc));
                }
                int length = cpbVar.r(cpbVar.W, false).length();
                int i4 = cpbVar.v;
                if (i4 >= 0 && i4 <= length) {
                    cpbVar.h(i4, lj2Var, false);
                    Layout layout = (Layout) lj2Var.d;
                    if (layout != null) {
                        boolean z3 = false;
                        int i5 = cpbVar.v - lj2Var.a;
                        int length2 = layout.getText().length();
                        if (i5 > length2) {
                            i5 = length2;
                        }
                        int lineForOffset = layout.getLineForOffset(i5);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i5);
                        ibbVar = ibbVar2;
                        int lineBottom = (int) (layout.getLineBottom(lineForOffset) + lj2Var.b);
                        float f5 = primaryHorizontal + lj2Var.c;
                        Rect rect = (Rect) lj2Var.e;
                        if (rect != null) {
                            f5 = rect.right - cpbVar.a;
                            lineBottom = rect.bottom - cpbVar.b;
                            isRtlCharAt2 = false;
                        } else {
                            isRtlCharAt2 = layout.isRtlCharAt(cpbVar.v);
                        }
                        float f6 = lineBottom;
                        float f7 = f3 + f6;
                        if (f7 <= cpbVar.d0 + i3 || f7 >= cpbVar.F.getMeasuredHeight()) {
                            i = i3;
                            rectF2.setEmpty();
                            z = z3;
                        } else if (isRtlCharAt2) {
                            i = i3;
                            canvas.save();
                            float f8 = M;
                            canvas.translate(f5 - f8, f6);
                            float interpolation = overshootInterpolator.getInterpolation(cpbVar.V);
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
                            rectF2.inset(-gl.M(8.0f), -gl.M(8.0f));
                            z = z3;
                        } else {
                            canvas.save();
                            canvas.translate(f5, f6);
                            float interpolation2 = overshootInterpolator.getInterpolation(cpbVar.V);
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
                            rectF2.inset(-gl.M(8.0f), -gl.M(8.0f));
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
                ibbVar = ibbVar2;
                i = i3;
                z = false;
                i2 = z ? 1 : 0;
                z2 = z;
                canvas.restore();
                r19 = z2;
            } else {
                ibbVar = ibbVar2;
                i = i3;
                c = 1;
                r19 = 0;
                f = 2.0f;
                f2 = 8.0f;
                i2 = 0;
            }
            cpbVar.N();
            if (cpbVar.W != null) {
                canvas.save();
                int[] k2 = cpbVar.k();
                float f14 = k2[c] + cpbVar.b;
                float f15 = k2[r19] + cpbVar.a;
                canvas.translate(f15, f14);
                boolean z4 = r19;
                int length3 = cpbVar.r(cpbVar.W, z4).length();
                int i6 = cpbVar.u;
                if (i6 >= 0 && i6 <= length3) {
                    cpbVar.h(i6, lj2Var, z4);
                    Layout layout2 = (Layout) lj2Var.d;
                    if (layout2 != null) {
                        int i7 = cpbVar.u - lj2Var.a;
                        int lineForOffset2 = layout2.getLineForOffset(i7);
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(i7);
                        int lineBottom2 = (int) (layout2.getLineBottom(lineForOffset2) + lj2Var.b);
                        float f16 = primaryHorizontal2 + lj2Var.c;
                        Rect rect2 = (Rect) lj2Var.e;
                        if (rect2 != null) {
                            f16 = rect2.left - cpbVar.a;
                            lineBottom2 = rect2.bottom - cpbVar.b;
                            isRtlCharAt = false;
                        } else {
                            isRtlCharAt = layout2.isRtlCharAt(cpbVar.u);
                        }
                        float f17 = lineBottom2;
                        float f18 = f14 + f17;
                        if (f18 <= i + cpbVar.d0 || f18 >= cpbVar.F.getMeasuredHeight()) {
                            if (f18 > 0.0f && f18 - cpbVar.l() < cpbVar.F.getMeasuredHeight()) {
                                i2++;
                            }
                            rectF.setEmpty();
                        } else if (isRtlCharAt) {
                            canvas.save();
                            canvas.translate(f16, f17);
                            float interpolation3 = overshootInterpolator.getInterpolation(cpbVar.V);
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
                            rectF.inset(-gl.M(f2), -gl.M(f2));
                        } else {
                            canvas.save();
                            float f22 = M;
                            canvas.translate(f16 - f22, f17);
                            float interpolation4 = overshootInterpolator.getInterpolation(cpbVar.V);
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
                            rectF.inset(-gl.M(f2), -gl.M(f2));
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
            if (i2 != 0 && cpbVar.i) {
                if (!cpbVar.j) {
                    cpbVar.M();
                }
                cpbVar.T(cpbVar.b0);
                if (cpbVar.I != cpbVar.H || cpbVar.L != cpbVar.K) {
                    invalidate();
                }
            }
            if (!cpbVar.Q) {
                gl.r(ibbVar);
                gl.d3(ibbVar);
            }
            yl4 yl4Var = cpbVar.Y;
            if (yl4Var != null) {
                yl4Var.invalidateContentRect();
                yl4 yl4Var2 = cpbVar.Y;
                if (yl4Var2 != null) {
                    yl4Var2.c();
                }
            }
            if (cpbVar.k) {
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
        cpb cpbVar = this.r;
        ibb ibbVar = cpbVar.m0;
        nob nobVar = cpbVar.e0;
        lj2 lj2Var = cpbVar.a0;
        boolean z2 = false;
        if (cpbVar.w()) {
            if (motionEvent.getPointerCount() > 1) {
                return cpbVar.i;
            }
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int i = cpbVar.b0 - x;
            cpbVar.b0 = x;
            int action = motionEvent.getAction();
            if (action == 0) {
                if (!cpbVar.i) {
                    float f3 = x;
                    float f4 = y;
                    if (cpbVar.S.contains(f3, f4)) {
                        cpbVar.N();
                        if (cpbVar.W != null) {
                            cpbVar.i = true;
                            cpbVar.j = true;
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A = cpbVar.A(cpbVar.u);
                            float l = cpbVar.l() / 2;
                            int[] k = cpbVar.k();
                            if (cpbVar.h0) {
                                cpbVar.f = ((A[0] + cpbVar.a) + k[0]) - x;
                            } else {
                                cpbVar.f = 0.0f;
                            }
                            cpbVar.g = (((A[1] + cpbVar.b) + k[1]) - y) - l;
                            cpbVar.t();
                            cpbVar.C.invalidate();
                            return true;
                        }
                    } else {
                        if (!cpbVar.T.contains(f3, f4)) {
                            cpbVar.i = false;
                            cpbVar.e = true;
                            return cpbVar.i;
                        }
                        cpbVar.M();
                        if (cpbVar.W != null) {
                            cpbVar.i = true;
                            cpbVar.j = false;
                            ViewParent parent3 = getParent();
                            if (parent3 != null) {
                                parent3.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A2 = cpbVar.A(cpbVar.v);
                            float l2 = cpbVar.l() / 2;
                            int[] k2 = cpbVar.k();
                            cpbVar.f = ((A2[0] + cpbVar.a) + k2[0]) - x;
                            cpbVar.g = (((A2[1] + cpbVar.b) + k2[1]) - y) - l2;
                            cpbVar.T(cpbVar.b0);
                            cpbVar.t();
                            cpbVar.C.invalidate();
                            return true;
                        }
                    }
                }
                return true;
            }
            if (action != 1) {
                if (action == 2) {
                    if (cpbVar.i) {
                        if (cpbVar.j) {
                            cpbVar.N();
                        } else {
                            cpbVar.M();
                        }
                        if (cpbVar.W == null) {
                            return cpbVar.i;
                        }
                        int i2 = (int) (x + cpbVar.f);
                        int i3 = (int) (y + cpbVar.g);
                        boolean O = cpbVar.O(i2, i3);
                        if (cpbVar.W != null) {
                            if (cpbVar.j) {
                                cpbVar.h(cpbVar.u, lj2Var, false);
                            } else {
                                cpbVar.h(cpbVar.v, lj2Var, false);
                            }
                            if (((Layout) lj2Var.d) != null) {
                                float f5 = lj2Var.b;
                                xob xobVar = cpbVar.W;
                                int[] k3 = cpbVar.k();
                                int i4 = i3 - k3[1];
                                int i5 = i2 - k3[0];
                                boolean z3 = cpbVar.E != null;
                                boolean z4 = z3 && y - cpbVar.m > cpbVar.F.getMeasuredHeight() - cpbVar.n() && (cpbVar.j0 || cpbVar.Z || cpbVar.W.getBottom() > cpbVar.F.getMeasuredHeight() - cpbVar.n());
                                if (z3) {
                                    if (y < cpbVar.o() + ((View) cpbVar.F.getParent()).getTop() && (cpbVar.Z || cpbVar.W.getTop() < cpbVar.o())) {
                                        z = true;
                                        if (!z4 || z) {
                                            if (!cpbVar.N) {
                                                cpbVar.N = true;
                                                gl.d3(nobVar);
                                            }
                                            cpbVar.O = z4;
                                            if (z4) {
                                                f = -cpbVar.W.getTop();
                                                f2 = cpbVar.g;
                                            } else {
                                                f = cpbVar.F.getMeasuredHeight() - cpbVar.W.getTop();
                                                f2 = cpbVar.g;
                                            }
                                            i4 = (int) (f + f2);
                                        } else if (cpbVar.N) {
                                            cpbVar.N = false;
                                            gl.r(nobVar);
                                        }
                                        j = cpbVar.j(i5, i4, cpbVar.a, cpbVar.b, cpbVar.W, false);
                                        if (j >= 0) {
                                            if (cpbVar.R) {
                                                if (!O) {
                                                    if (j < cpbVar.u) {
                                                        cpbVar.R = false;
                                                        cpbVar.j = true;
                                                        cpbVar.t();
                                                    } else if (j > cpbVar.v) {
                                                        cpbVar.R = false;
                                                        cpbVar.j = false;
                                                        cpbVar.t();
                                                    }
                                                }
                                            }
                                            if (cpbVar.j) {
                                                if (cpbVar.u != j && cpbVar.b(j)) {
                                                    CharSequence r = cpbVar.r(cpbVar.W, false);
                                                    cpbVar.h(j, lj2Var, false);
                                                    Layout layout = (Layout) lj2Var.d;
                                                    cpbVar.h(cpbVar.u, lj2Var, false);
                                                    Layout layout2 = (Layout) lj2Var.d;
                                                    if (layout != null && layout2 != null) {
                                                        int i6 = j;
                                                        while (true) {
                                                            int i7 = i6 - 1;
                                                            if (i7 < 0 || !cpb.x(r.charAt(i7))) {
                                                                break;
                                                            }
                                                            i6--;
                                                        }
                                                        int lineForOffset = layout2.getLineForOffset(i6);
                                                        int lineForOffset2 = layout2.getLineForOffset(cpbVar.u);
                                                        int lineForOffset3 = layout2.getLineForOffset(j);
                                                        if (O || layout != layout2 || (lineForOffset3 != layout2.getLineForOffset(cpbVar.u) && lineForOffset3 == lineForOffset)) {
                                                            cpbVar.z(j, i6, O, cpbVar.a0.b, f5, xobVar);
                                                            gl.X3(cpbVar.C);
                                                            cpbVar.v();
                                                        } else if (-1 == layout2.getParagraphDirection(layout2.getLineForOffset(j)) || layout2.isRtlCharAt(j) || lineForOffset != lineForOffset2 || lineForOffset3 != lineForOffset) {
                                                            cpbVar.u = j;
                                                            int i8 = cpbVar.v;
                                                            if (j > i8) {
                                                                cpbVar.v = j;
                                                                cpbVar.u = i8;
                                                                cpbVar.j = false;
                                                            }
                                                            gl.X3(cpbVar.C);
                                                            cpbVar.v();
                                                        } else {
                                                            int i9 = j;
                                                            while (true) {
                                                                int i10 = i9 + 1;
                                                                if (i10 >= r.length() || !cpb.x(r.charAt(i10))) {
                                                                    break;
                                                                }
                                                                i9 = i10;
                                                            }
                                                            int abs = Math.abs(j - i6);
                                                            int abs2 = Math.abs(j - i9);
                                                            if (cpbVar.y) {
                                                                cpbVar.y = i >= 0;
                                                            }
                                                            int i11 = j - 1;
                                                            boolean z5 = i11 > 0 && cpb.x(r.charAt(i11));
                                                            if (j >= r.length()) {
                                                                j = r.length();
                                                                charAt = '\n';
                                                            } else {
                                                                charAt = r.charAt(j);
                                                            }
                                                            if (cpbVar.u >= r.length()) {
                                                                cpbVar.u = r.length();
                                                                charAt2 = '\n';
                                                            } else {
                                                                charAt2 = r.charAt(cpbVar.u);
                                                            }
                                                            int i12 = cpbVar.u;
                                                            if ((j < i12 && abs < abs2) || ((j > i12 && i < 0) || !cpb.x(charAt) || ((cpb.x(charAt2) && !cpbVar.y) || j == 0 || !z5 || charAt2 == '\n'))) {
                                                                if (!cpbVar.y || j != 1) {
                                                                    if (j >= cpbVar.u || !cpb.x(charAt) || ((cpb.x(charAt2) && !cpbVar.y) || charAt2 == '\n')) {
                                                                        cpbVar.u = j;
                                                                        i6 = j;
                                                                    } else {
                                                                        cpbVar.u = i6;
                                                                        cpbVar.y = true;
                                                                    }
                                                                    int i13 = cpbVar.v;
                                                                    if (i6 > i13) {
                                                                        cpbVar.v = i6;
                                                                        cpbVar.u = i13;
                                                                        cpbVar.j = false;
                                                                    }
                                                                    gl.X3(cpbVar.C);
                                                                    cpbVar.v();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                cpbVar.E();
                                            } else {
                                                if (j != cpbVar.v && cpbVar.b(j)) {
                                                    CharSequence r2 = cpbVar.r(cpbVar.W, false);
                                                    int i14 = j;
                                                    while (i14 < r2.length() && cpb.x(r2.charAt(i14))) {
                                                        i14++;
                                                    }
                                                    cpbVar.h(j, lj2Var, false);
                                                    Layout layout3 = (Layout) lj2Var.d;
                                                    cpbVar.h(cpbVar.v, lj2Var, false);
                                                    Layout layout4 = (Layout) lj2Var.d;
                                                    if (layout3 != null && layout4 != null) {
                                                        if (j > r2.length()) {
                                                            j = r2.length();
                                                        }
                                                        int lineForOffset4 = layout4.getLineForOffset(i14);
                                                        int lineForOffset5 = layout4.getLineForOffset(cpbVar.v);
                                                        int lineForOffset6 = layout4.getLineForOffset(j);
                                                        if (O || layout3 != layout4 || (lineForOffset6 != layout4.getLineForOffset(cpbVar.v) && lineForOffset6 == lineForOffset4)) {
                                                            cpbVar.z(j, i14, O, cpbVar.a0.b, f5, xobVar);
                                                            gl.X3(cpbVar.C);
                                                            cpbVar.v();
                                                        } else if (-1 == layout4.getParagraphDirection(layout4.getLineForOffset(j)) || layout4.isRtlCharAt(j) || lineForOffset5 != lineForOffset4 || lineForOffset6 != lineForOffset4) {
                                                            cpbVar.v = j;
                                                            int i15 = cpbVar.u;
                                                            if (i15 > j) {
                                                                cpbVar.v = i15;
                                                                cpbVar.u = j;
                                                                cpbVar.j = true;
                                                            }
                                                            gl.X3(cpbVar.C);
                                                            cpbVar.v();
                                                        } else {
                                                            int i16 = j;
                                                            while (true) {
                                                                int i17 = i16 - 1;
                                                                if (i17 < 0 || !cpb.x(r2.charAt(i17))) {
                                                                    break;
                                                                }
                                                                i16--;
                                                            }
                                                            int abs3 = Math.abs(j - i14);
                                                            int abs4 = Math.abs(j - i16);
                                                            int i18 = j - 1;
                                                            boolean z6 = i18 > 0 && cpb.x(r2.charAt(i18));
                                                            if (cpbVar.y) {
                                                                cpbVar.y = i <= 0;
                                                            }
                                                            int i19 = cpbVar.v;
                                                            if (i19 > 0 && cpb.x(r2.charAt(i19 - 1))) {
                                                                z2 = true;
                                                            }
                                                            int i20 = cpbVar.v;
                                                            if ((j > i20 && abs3 <= abs4) || ((j < i20 && i > 0) || !z6 || (z2 && !cpbVar.y))) {
                                                                if (j <= i20 || !z6 || (z2 && !cpbVar.y)) {
                                                                    cpbVar.v = j;
                                                                    i14 = j;
                                                                } else {
                                                                    cpbVar.v = i14;
                                                                    cpbVar.y = true;
                                                                }
                                                                int i21 = cpbVar.u;
                                                                if (i21 > i14) {
                                                                    cpbVar.v = i21;
                                                                    cpbVar.u = i14;
                                                                    cpbVar.j = true;
                                                                }
                                                                gl.X3(cpbVar.C);
                                                                cpbVar.v();
                                                            }
                                                        }
                                                    }
                                                }
                                                cpbVar.E();
                                            }
                                        }
                                        cpbVar.T(cpbVar.b0);
                                    }
                                }
                                z = false;
                                if (z4) {
                                }
                                if (!cpbVar.N) {
                                }
                                cpbVar.O = z4;
                                if (z4) {
                                }
                                i4 = (int) (f + f2);
                                j = cpbVar.j(i5, i4, cpbVar.a, cpbVar.b, cpbVar.W, false);
                                if (j >= 0) {
                                }
                                cpbVar.T(cpbVar.b0);
                            }
                        }
                        return true;
                    }
                }
                return cpbVar.i;
            }
            cpbVar.u();
            if (cpbVar.i && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            cpbVar.i = false;
            cpbVar.R = false;
            cpbVar.k = false;
            if (cpbVar.w()) {
                cpbVar.C.invalidate();
                gl.r(ibbVar);
                gl.d3(ibbVar);
                cpbVar.S();
            }
            if (cpbVar.N) {
                cpbVar.N = false;
                gl.r(nobVar);
            }
            return cpbVar.i;
        }
        return false;
    }
}
