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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class jwb extends View {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    Path e;
    public final ArrayList f;
    public float h;
    public float n;
    public final /* synthetic */ kwb r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jwb(kwb kwbVar, Context context) {
        super(context);
        this.r = kwbVar;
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
        kwb kwbVar = this.r;
        if (kwbVar.w() && !kwbVar.i) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
                this.d = System.currentTimeMillis();
            } else if (action == 1 && System.currentTimeMillis() - this.d < 200 && b4f.b((int) this.b, (int) this.c, (int) motionEvent.getX(), (int) motionEvent.getY()) < kwbVar.m) {
                kwbVar.J(motionEvent.getRawX(), motionEvent.getRawY());
                kwbVar.t();
                kwbVar.e(false);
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
        kwb kwbVar = this.r;
        if (!kwbVar.i0 || (viewGroup = kwbVar.F) == null) {
            return;
        }
        viewGroup.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [android.view.View, jwb] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        vtb vtbVar;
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
        kwb kwbVar = this.r;
        vtb vtbVar2 = kwbVar.m0;
        OvershootInterpolator overshootInterpolator = kwbVar.c0;
        RectF rectF = kwbVar.S;
        RectF rectF2 = kwbVar.T;
        nl2 nl2Var = kwbVar.a0;
        if (kwbVar.w()) {
            int M = bm.M(22.0f);
            int i3 = kwbVar.x;
            kwbVar.M();
            fwb fwbVar = kwbVar.W;
            Paint paint = this.a;
            if (fwbVar != null) {
                canvas.save();
                int[] k = kwbVar.k();
                f = 2.0f;
                float f3 = k[1] + kwbVar.b;
                c = 1;
                float f4 = k[0] + kwbVar.a;
                canvas.translate(f4, f3);
                fwb fwbVar2 = kwbVar.W;
                f2 = 8.0f;
                xa7 messageObject = fwbVar2 instanceof yd2 ? ((yd2) fwbVar2).getMessageObject() : null;
                if (messageObject == null || !messageObject.Q3()) {
                    paint.setColor(kwbVar.s(vxb.gg));
                } else {
                    paint.setColor(kwbVar.s(vxb.Hc));
                }
                int length = kwbVar.r(kwbVar.W, false).length();
                int i4 = kwbVar.v;
                if (i4 >= 0 && i4 <= length) {
                    kwbVar.h(i4, nl2Var, false);
                    Layout layout = (Layout) nl2Var.d;
                    if (layout != null) {
                        boolean z3 = false;
                        int i5 = kwbVar.v - nl2Var.a;
                        int length2 = layout.getText().length();
                        if (i5 > length2) {
                            i5 = length2;
                        }
                        int lineForOffset = layout.getLineForOffset(i5);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i5);
                        vtbVar = vtbVar2;
                        int lineBottom = (int) (layout.getLineBottom(lineForOffset) + nl2Var.b);
                        float f5 = primaryHorizontal + nl2Var.c;
                        Rect rect = (Rect) nl2Var.e;
                        if (rect != null) {
                            f5 = rect.right - kwbVar.a;
                            lineBottom = rect.bottom - kwbVar.b;
                            isRtlCharAt2 = false;
                        } else {
                            isRtlCharAt2 = layout.isRtlCharAt(kwbVar.v);
                        }
                        float f6 = lineBottom;
                        float f7 = f3 + f6;
                        if (f7 <= kwbVar.d0 + i3 || f7 >= kwbVar.F.getMeasuredHeight()) {
                            i = i3;
                            rectF2.setEmpty();
                            z = z3;
                        } else if (isRtlCharAt2) {
                            i = i3;
                            canvas.save();
                            float f8 = M;
                            canvas.translate(f5 - f8, f6);
                            float interpolation = overshootInterpolator.getInterpolation(kwbVar.V);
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
                            rectF2.inset(-bm.M(8.0f), -bm.M(8.0f));
                            z = z3;
                        } else {
                            canvas.save();
                            canvas.translate(f5, f6);
                            float interpolation2 = overshootInterpolator.getInterpolation(kwbVar.V);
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
                            rectF2.inset(-bm.M(8.0f), -bm.M(8.0f));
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
                vtbVar = vtbVar2;
                i = i3;
                z = false;
                i2 = z ? 1 : 0;
                z2 = z;
                canvas.restore();
                r19 = z2;
            } else {
                vtbVar = vtbVar2;
                i = i3;
                c = 1;
                r19 = 0;
                f = 2.0f;
                f2 = 8.0f;
                i2 = 0;
            }
            kwbVar.N();
            if (kwbVar.W != null) {
                canvas.save();
                int[] k2 = kwbVar.k();
                float f14 = k2[c] + kwbVar.b;
                float f15 = k2[r19] + kwbVar.a;
                canvas.translate(f15, f14);
                boolean z4 = r19;
                int length3 = kwbVar.r(kwbVar.W, z4).length();
                int i6 = kwbVar.u;
                if (i6 >= 0 && i6 <= length3) {
                    kwbVar.h(i6, nl2Var, z4);
                    Layout layout2 = (Layout) nl2Var.d;
                    if (layout2 != null) {
                        int i7 = kwbVar.u - nl2Var.a;
                        int lineForOffset2 = layout2.getLineForOffset(i7);
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(i7);
                        int lineBottom2 = (int) (layout2.getLineBottom(lineForOffset2) + nl2Var.b);
                        float f16 = primaryHorizontal2 + nl2Var.c;
                        Rect rect2 = (Rect) nl2Var.e;
                        if (rect2 != null) {
                            f16 = rect2.left - kwbVar.a;
                            lineBottom2 = rect2.bottom - kwbVar.b;
                            isRtlCharAt = false;
                        } else {
                            isRtlCharAt = layout2.isRtlCharAt(kwbVar.u);
                        }
                        float f17 = lineBottom2;
                        float f18 = f14 + f17;
                        if (f18 <= i + kwbVar.d0 || f18 >= kwbVar.F.getMeasuredHeight()) {
                            if (f18 > 0.0f && f18 - kwbVar.l() < kwbVar.F.getMeasuredHeight()) {
                                i2++;
                            }
                            rectF.setEmpty();
                        } else if (isRtlCharAt) {
                            canvas.save();
                            canvas.translate(f16, f17);
                            float interpolation3 = overshootInterpolator.getInterpolation(kwbVar.V);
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
                            rectF.inset(-bm.M(f2), -bm.M(f2));
                        } else {
                            canvas.save();
                            float f22 = M;
                            canvas.translate(f16 - f22, f17);
                            float interpolation4 = overshootInterpolator.getInterpolation(kwbVar.V);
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
                            rectF.inset(-bm.M(f2), -bm.M(f2));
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
            if (i2 != 0 && kwbVar.i) {
                if (!kwbVar.j) {
                    kwbVar.M();
                }
                kwbVar.T(kwbVar.b0);
                if (kwbVar.I != kwbVar.H || kwbVar.L != kwbVar.K) {
                    invalidate();
                }
            }
            if (!kwbVar.Q) {
                bm.r(vtbVar);
                bm.f3(vtbVar);
            }
            xo4 xo4Var = kwbVar.Y;
            if (xo4Var != null) {
                xo4Var.invalidateContentRect();
                xo4 xo4Var2 = kwbVar.Y;
                if (xo4Var2 != null) {
                    xo4Var2.c();
                }
            }
            if (kwbVar.k) {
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
        kwb kwbVar = this.r;
        vtb vtbVar = kwbVar.m0;
        vvb vvbVar = kwbVar.e0;
        nl2 nl2Var = kwbVar.a0;
        boolean z2 = false;
        if (kwbVar.w()) {
            if (motionEvent.getPointerCount() > 1) {
                return kwbVar.i;
            }
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int i = kwbVar.b0 - x;
            kwbVar.b0 = x;
            int action = motionEvent.getAction();
            if (action == 0) {
                if (!kwbVar.i) {
                    float f3 = x;
                    float f4 = y;
                    if (kwbVar.S.contains(f3, f4)) {
                        kwbVar.N();
                        if (kwbVar.W != null) {
                            kwbVar.i = true;
                            kwbVar.j = true;
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A = kwbVar.A(kwbVar.u);
                            float l = kwbVar.l() / 2;
                            int[] k = kwbVar.k();
                            if (kwbVar.h0) {
                                kwbVar.f = ((A[0] + kwbVar.a) + k[0]) - x;
                            } else {
                                kwbVar.f = 0.0f;
                            }
                            kwbVar.g = (((A[1] + kwbVar.b) + k[1]) - y) - l;
                            kwbVar.t();
                            kwbVar.C.invalidate();
                            return true;
                        }
                    } else {
                        if (!kwbVar.T.contains(f3, f4)) {
                            kwbVar.i = false;
                            kwbVar.e = true;
                            return kwbVar.i;
                        }
                        kwbVar.M();
                        if (kwbVar.W != null) {
                            kwbVar.i = true;
                            kwbVar.j = false;
                            ViewParent parent3 = getParent();
                            if (parent3 != null) {
                                parent3.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A2 = kwbVar.A(kwbVar.v);
                            float l2 = kwbVar.l() / 2;
                            int[] k2 = kwbVar.k();
                            kwbVar.f = ((A2[0] + kwbVar.a) + k2[0]) - x;
                            kwbVar.g = (((A2[1] + kwbVar.b) + k2[1]) - y) - l2;
                            kwbVar.T(kwbVar.b0);
                            kwbVar.t();
                            kwbVar.C.invalidate();
                            return true;
                        }
                    }
                }
                return true;
            }
            if (action != 1) {
                if (action == 2) {
                    if (kwbVar.i) {
                        if (kwbVar.j) {
                            kwbVar.N();
                        } else {
                            kwbVar.M();
                        }
                        if (kwbVar.W == null) {
                            return kwbVar.i;
                        }
                        int i2 = (int) (x + kwbVar.f);
                        int i3 = (int) (y + kwbVar.g);
                        boolean O = kwbVar.O(i2, i3);
                        if (kwbVar.W != null) {
                            if (kwbVar.j) {
                                kwbVar.h(kwbVar.u, nl2Var, false);
                            } else {
                                kwbVar.h(kwbVar.v, nl2Var, false);
                            }
                            if (((Layout) nl2Var.d) != null) {
                                float f5 = nl2Var.b;
                                fwb fwbVar = kwbVar.W;
                                int[] k3 = kwbVar.k();
                                int i4 = i3 - k3[1];
                                int i5 = i2 - k3[0];
                                boolean z3 = kwbVar.E != null;
                                boolean z4 = z3 && y - kwbVar.m > kwbVar.F.getMeasuredHeight() - kwbVar.n() && (kwbVar.j0 || kwbVar.Z || kwbVar.W.getBottom() > kwbVar.F.getMeasuredHeight() - kwbVar.n());
                                if (z3) {
                                    if (y < kwbVar.o() + ((View) kwbVar.F.getParent()).getTop() && (kwbVar.Z || kwbVar.W.getTop() < kwbVar.o())) {
                                        z = true;
                                        if (!z4 || z) {
                                            if (!kwbVar.N) {
                                                kwbVar.N = true;
                                                bm.f3(vvbVar);
                                            }
                                            kwbVar.O = z4;
                                            if (z4) {
                                                f = -kwbVar.W.getTop();
                                                f2 = kwbVar.g;
                                            } else {
                                                f = kwbVar.F.getMeasuredHeight() - kwbVar.W.getTop();
                                                f2 = kwbVar.g;
                                            }
                                            i4 = (int) (f + f2);
                                        } else if (kwbVar.N) {
                                            kwbVar.N = false;
                                            bm.r(vvbVar);
                                        }
                                        j = kwbVar.j(i5, i4, kwbVar.a, kwbVar.b, kwbVar.W, false);
                                        if (j >= 0) {
                                            if (kwbVar.R) {
                                                if (!O) {
                                                    if (j < kwbVar.u) {
                                                        kwbVar.R = false;
                                                        kwbVar.j = true;
                                                        kwbVar.t();
                                                    } else if (j > kwbVar.v) {
                                                        kwbVar.R = false;
                                                        kwbVar.j = false;
                                                        kwbVar.t();
                                                    }
                                                }
                                            }
                                            if (kwbVar.j) {
                                                if (kwbVar.u != j && kwbVar.b(j)) {
                                                    CharSequence r = kwbVar.r(kwbVar.W, false);
                                                    kwbVar.h(j, nl2Var, false);
                                                    Layout layout = (Layout) nl2Var.d;
                                                    kwbVar.h(kwbVar.u, nl2Var, false);
                                                    Layout layout2 = (Layout) nl2Var.d;
                                                    if (layout != null && layout2 != null) {
                                                        int i6 = j;
                                                        while (true) {
                                                            int i7 = i6 - 1;
                                                            if (i7 < 0 || !kwb.x(r.charAt(i7))) {
                                                                break;
                                                            }
                                                            i6--;
                                                        }
                                                        int lineForOffset = layout2.getLineForOffset(i6);
                                                        int lineForOffset2 = layout2.getLineForOffset(kwbVar.u);
                                                        int lineForOffset3 = layout2.getLineForOffset(j);
                                                        if (O || layout != layout2 || (lineForOffset3 != layout2.getLineForOffset(kwbVar.u) && lineForOffset3 == lineForOffset)) {
                                                            kwbVar.z(j, i6, O, kwbVar.a0.b, f5, fwbVar);
                                                            bm.Z3(kwbVar.C);
                                                            kwbVar.v();
                                                        } else if (-1 == layout2.getParagraphDirection(layout2.getLineForOffset(j)) || layout2.isRtlCharAt(j) || lineForOffset != lineForOffset2 || lineForOffset3 != lineForOffset) {
                                                            kwbVar.u = j;
                                                            int i8 = kwbVar.v;
                                                            if (j > i8) {
                                                                kwbVar.v = j;
                                                                kwbVar.u = i8;
                                                                kwbVar.j = false;
                                                            }
                                                            bm.Z3(kwbVar.C);
                                                            kwbVar.v();
                                                        } else {
                                                            int i9 = j;
                                                            while (true) {
                                                                int i10 = i9 + 1;
                                                                if (i10 >= r.length() || !kwb.x(r.charAt(i10))) {
                                                                    break;
                                                                }
                                                                i9 = i10;
                                                            }
                                                            int abs = Math.abs(j - i6);
                                                            int abs2 = Math.abs(j - i9);
                                                            if (kwbVar.y) {
                                                                kwbVar.y = i >= 0;
                                                            }
                                                            int i11 = j - 1;
                                                            boolean z5 = i11 > 0 && kwb.x(r.charAt(i11));
                                                            if (j >= r.length()) {
                                                                j = r.length();
                                                                charAt = '\n';
                                                            } else {
                                                                charAt = r.charAt(j);
                                                            }
                                                            if (kwbVar.u >= r.length()) {
                                                                kwbVar.u = r.length();
                                                                charAt2 = '\n';
                                                            } else {
                                                                charAt2 = r.charAt(kwbVar.u);
                                                            }
                                                            int i12 = kwbVar.u;
                                                            if ((j < i12 && abs < abs2) || ((j > i12 && i < 0) || !kwb.x(charAt) || ((kwb.x(charAt2) && !kwbVar.y) || j == 0 || !z5 || charAt2 == '\n'))) {
                                                                if (!kwbVar.y || j != 1) {
                                                                    if (j >= kwbVar.u || !kwb.x(charAt) || ((kwb.x(charAt2) && !kwbVar.y) || charAt2 == '\n')) {
                                                                        kwbVar.u = j;
                                                                        i6 = j;
                                                                    } else {
                                                                        kwbVar.u = i6;
                                                                        kwbVar.y = true;
                                                                    }
                                                                    int i13 = kwbVar.v;
                                                                    if (i6 > i13) {
                                                                        kwbVar.v = i6;
                                                                        kwbVar.u = i13;
                                                                        kwbVar.j = false;
                                                                    }
                                                                    bm.Z3(kwbVar.C);
                                                                    kwbVar.v();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                kwbVar.E();
                                            } else {
                                                if (j != kwbVar.v && kwbVar.b(j)) {
                                                    CharSequence r2 = kwbVar.r(kwbVar.W, false);
                                                    int i14 = j;
                                                    while (i14 < r2.length() && kwb.x(r2.charAt(i14))) {
                                                        i14++;
                                                    }
                                                    kwbVar.h(j, nl2Var, false);
                                                    Layout layout3 = (Layout) nl2Var.d;
                                                    kwbVar.h(kwbVar.v, nl2Var, false);
                                                    Layout layout4 = (Layout) nl2Var.d;
                                                    if (layout3 != null && layout4 != null) {
                                                        if (j > r2.length()) {
                                                            j = r2.length();
                                                        }
                                                        int lineForOffset4 = layout4.getLineForOffset(i14);
                                                        int lineForOffset5 = layout4.getLineForOffset(kwbVar.v);
                                                        int lineForOffset6 = layout4.getLineForOffset(j);
                                                        if (O || layout3 != layout4 || (lineForOffset6 != layout4.getLineForOffset(kwbVar.v) && lineForOffset6 == lineForOffset4)) {
                                                            kwbVar.z(j, i14, O, kwbVar.a0.b, f5, fwbVar);
                                                            bm.Z3(kwbVar.C);
                                                            kwbVar.v();
                                                        } else if (-1 == layout4.getParagraphDirection(layout4.getLineForOffset(j)) || layout4.isRtlCharAt(j) || lineForOffset5 != lineForOffset4 || lineForOffset6 != lineForOffset4) {
                                                            kwbVar.v = j;
                                                            int i15 = kwbVar.u;
                                                            if (i15 > j) {
                                                                kwbVar.v = i15;
                                                                kwbVar.u = j;
                                                                kwbVar.j = true;
                                                            }
                                                            bm.Z3(kwbVar.C);
                                                            kwbVar.v();
                                                        } else {
                                                            int i16 = j;
                                                            while (true) {
                                                                int i17 = i16 - 1;
                                                                if (i17 < 0 || !kwb.x(r2.charAt(i17))) {
                                                                    break;
                                                                }
                                                                i16--;
                                                            }
                                                            int abs3 = Math.abs(j - i14);
                                                            int abs4 = Math.abs(j - i16);
                                                            int i18 = j - 1;
                                                            boolean z6 = i18 > 0 && kwb.x(r2.charAt(i18));
                                                            if (kwbVar.y) {
                                                                kwbVar.y = i <= 0;
                                                            }
                                                            int i19 = kwbVar.v;
                                                            if (i19 > 0 && kwb.x(r2.charAt(i19 - 1))) {
                                                                z2 = true;
                                                            }
                                                            int i20 = kwbVar.v;
                                                            if ((j > i20 && abs3 <= abs4) || ((j < i20 && i > 0) || !z6 || (z2 && !kwbVar.y))) {
                                                                if (j <= i20 || !z6 || (z2 && !kwbVar.y)) {
                                                                    kwbVar.v = j;
                                                                    i14 = j;
                                                                } else {
                                                                    kwbVar.v = i14;
                                                                    kwbVar.y = true;
                                                                }
                                                                int i21 = kwbVar.u;
                                                                if (i21 > i14) {
                                                                    kwbVar.v = i21;
                                                                    kwbVar.u = i14;
                                                                    kwbVar.j = true;
                                                                }
                                                                bm.Z3(kwbVar.C);
                                                                kwbVar.v();
                                                            }
                                                        }
                                                    }
                                                }
                                                kwbVar.E();
                                            }
                                        }
                                        kwbVar.T(kwbVar.b0);
                                    }
                                }
                                z = false;
                                if (z4) {
                                }
                                if (!kwbVar.N) {
                                }
                                kwbVar.O = z4;
                                if (z4) {
                                }
                                i4 = (int) (f + f2);
                                j = kwbVar.j(i5, i4, kwbVar.a, kwbVar.b, kwbVar.W, false);
                                if (j >= 0) {
                                }
                                kwbVar.T(kwbVar.b0);
                            }
                        }
                        return true;
                    }
                }
                return kwbVar.i;
            }
            kwbVar.u();
            if (kwbVar.i && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            kwbVar.i = false;
            kwbVar.R = false;
            kwbVar.k = false;
            if (kwbVar.w()) {
                kwbVar.C.invalidate();
                bm.r(vtbVar);
                bm.f3(vtbVar);
                kwbVar.S();
            }
            if (kwbVar.N) {
                kwbVar.N = false;
                bm.r(vvbVar);
            }
            return kwbVar.i;
        }
        return false;
    }
}
