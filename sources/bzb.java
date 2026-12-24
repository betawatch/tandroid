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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class bzb extends View {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    Path e;
    public final ArrayList f;
    public float h;
    public float n;
    public final /* synthetic */ czb r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bzb(czb czbVar, Context context) {
        super(context);
        this.r = czbVar;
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
        czb czbVar = this.r;
        if (czbVar.w() && !czbVar.i) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
                this.d = System.currentTimeMillis();
            } else if (action == 1 && System.currentTimeMillis() - this.d < 200 && s7f.b((int) this.b, (int) this.c, (int) motionEvent.getX(), (int) motionEvent.getY()) < czbVar.m) {
                czbVar.J(motionEvent.getRawX(), motionEvent.getRawY());
                czbVar.t();
                czbVar.e(false);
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
        czb czbVar = this.r;
        if (!czbVar.i0 || (viewGroup = czbVar.F) == null) {
            return;
        }
        viewGroup.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [android.view.View, bzb] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        eyb eybVar;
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
        czb czbVar = this.r;
        eyb eybVar2 = czbVar.m0;
        OvershootInterpolator overshootInterpolator = czbVar.c0;
        RectF rectF = czbVar.S;
        RectF rectF2 = czbVar.T;
        nl2 nl2Var = czbVar.a0;
        if (czbVar.w()) {
            int M = bm.M(22.0f);
            int i3 = czbVar.x;
            czbVar.M();
            xyb xybVar = czbVar.W;
            Paint paint = this.a;
            if (xybVar != null) {
                canvas.save();
                int[] k = czbVar.k();
                f = 2.0f;
                float f3 = k[1] + czbVar.b;
                c = 1;
                float f4 = k[0] + czbVar.a;
                canvas.translate(f4, f3);
                xyb xybVar2 = czbVar.W;
                f2 = 8.0f;
                fc7 messageObject = xybVar2 instanceof yd2 ? ((yd2) xybVar2).getMessageObject() : null;
                if (messageObject == null || !messageObject.Y3()) {
                    paint.setColor(czbVar.s(p0c.gg));
                } else {
                    paint.setColor(czbVar.s(p0c.Hc));
                }
                int length = czbVar.r(czbVar.W, false).length();
                int i4 = czbVar.v;
                if (i4 >= 0 && i4 <= length) {
                    czbVar.h(i4, nl2Var, false);
                    Layout layout = (Layout) nl2Var.d;
                    if (layout != null) {
                        boolean z3 = false;
                        int i5 = czbVar.v - nl2Var.a;
                        int length2 = layout.getText().length();
                        if (i5 > length2) {
                            i5 = length2;
                        }
                        int lineForOffset = layout.getLineForOffset(i5);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i5);
                        eybVar = eybVar2;
                        int lineBottom = (int) (layout.getLineBottom(lineForOffset) + nl2Var.b);
                        float f5 = primaryHorizontal + nl2Var.c;
                        Rect rect = (Rect) nl2Var.e;
                        if (rect != null) {
                            f5 = rect.right - czbVar.a;
                            lineBottom = rect.bottom - czbVar.b;
                            isRtlCharAt2 = false;
                        } else {
                            isRtlCharAt2 = layout.isRtlCharAt(czbVar.v);
                        }
                        float f6 = lineBottom;
                        float f7 = f3 + f6;
                        if (f7 <= czbVar.d0 + i3 || f7 >= czbVar.F.getMeasuredHeight()) {
                            i = i3;
                            rectF2.setEmpty();
                            z = z3;
                        } else if (isRtlCharAt2) {
                            i = i3;
                            canvas.save();
                            float f8 = M;
                            canvas.translate(f5 - f8, f6);
                            float interpolation = overshootInterpolator.getInterpolation(czbVar.V);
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
                            float interpolation2 = overshootInterpolator.getInterpolation(czbVar.V);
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
                eybVar = eybVar2;
                i = i3;
                z = false;
                i2 = z ? 1 : 0;
                z2 = z;
                canvas.restore();
                r19 = z2;
            } else {
                eybVar = eybVar2;
                i = i3;
                c = 1;
                r19 = 0;
                f = 2.0f;
                f2 = 8.0f;
                i2 = 0;
            }
            czbVar.N();
            if (czbVar.W != null) {
                canvas.save();
                int[] k2 = czbVar.k();
                float f14 = k2[c] + czbVar.b;
                float f15 = k2[r19] + czbVar.a;
                canvas.translate(f15, f14);
                boolean z4 = r19;
                int length3 = czbVar.r(czbVar.W, z4).length();
                int i6 = czbVar.u;
                if (i6 >= 0 && i6 <= length3) {
                    czbVar.h(i6, nl2Var, z4);
                    Layout layout2 = (Layout) nl2Var.d;
                    if (layout2 != null) {
                        int i7 = czbVar.u - nl2Var.a;
                        int lineForOffset2 = layout2.getLineForOffset(i7);
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(i7);
                        int lineBottom2 = (int) (layout2.getLineBottom(lineForOffset2) + nl2Var.b);
                        float f16 = primaryHorizontal2 + nl2Var.c;
                        Rect rect2 = (Rect) nl2Var.e;
                        if (rect2 != null) {
                            f16 = rect2.left - czbVar.a;
                            lineBottom2 = rect2.bottom - czbVar.b;
                            isRtlCharAt = false;
                        } else {
                            isRtlCharAt = layout2.isRtlCharAt(czbVar.u);
                        }
                        float f17 = lineBottom2;
                        float f18 = f14 + f17;
                        if (f18 <= i + czbVar.d0 || f18 >= czbVar.F.getMeasuredHeight()) {
                            if (f18 > 0.0f && f18 - czbVar.l() < czbVar.F.getMeasuredHeight()) {
                                i2++;
                            }
                            rectF.setEmpty();
                        } else if (isRtlCharAt) {
                            canvas.save();
                            canvas.translate(f16, f17);
                            float interpolation3 = overshootInterpolator.getInterpolation(czbVar.V);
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
                            float interpolation4 = overshootInterpolator.getInterpolation(czbVar.V);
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
            if (i2 != 0 && czbVar.i) {
                if (!czbVar.j) {
                    czbVar.M();
                }
                czbVar.T(czbVar.b0);
                if (czbVar.I != czbVar.H || czbVar.L != czbVar.K) {
                    invalidate();
                }
            }
            if (!czbVar.Q) {
                bm.r(eybVar);
                bm.g3(eybVar);
            }
            yo4 yo4Var = czbVar.Y;
            if (yo4Var != null) {
                yo4Var.invalidateContentRect();
                yo4 yo4Var2 = czbVar.Y;
                if (yo4Var2 != null) {
                    yo4Var2.c();
                }
            }
            if (czbVar.k) {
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
        czb czbVar = this.r;
        eyb eybVar = czbVar.m0;
        nyb nybVar = czbVar.e0;
        nl2 nl2Var = czbVar.a0;
        boolean z2 = false;
        if (czbVar.w()) {
            if (motionEvent.getPointerCount() > 1) {
                return czbVar.i;
            }
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int i = czbVar.b0 - x;
            czbVar.b0 = x;
            int action = motionEvent.getAction();
            if (action == 0) {
                if (!czbVar.i) {
                    float f3 = x;
                    float f4 = y;
                    if (czbVar.S.contains(f3, f4)) {
                        czbVar.N();
                        if (czbVar.W != null) {
                            czbVar.i = true;
                            czbVar.j = true;
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A = czbVar.A(czbVar.u);
                            float l = czbVar.l() / 2;
                            int[] k = czbVar.k();
                            if (czbVar.h0) {
                                czbVar.f = ((A[0] + czbVar.a) + k[0]) - x;
                            } else {
                                czbVar.f = 0.0f;
                            }
                            czbVar.g = (((A[1] + czbVar.b) + k[1]) - y) - l;
                            czbVar.t();
                            czbVar.C.invalidate();
                            return true;
                        }
                    } else {
                        if (!czbVar.T.contains(f3, f4)) {
                            czbVar.i = false;
                            czbVar.e = true;
                            return czbVar.i;
                        }
                        czbVar.M();
                        if (czbVar.W != null) {
                            czbVar.i = true;
                            czbVar.j = false;
                            ViewParent parent3 = getParent();
                            if (parent3 != null) {
                                parent3.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A2 = czbVar.A(czbVar.v);
                            float l2 = czbVar.l() / 2;
                            int[] k2 = czbVar.k();
                            czbVar.f = ((A2[0] + czbVar.a) + k2[0]) - x;
                            czbVar.g = (((A2[1] + czbVar.b) + k2[1]) - y) - l2;
                            czbVar.T(czbVar.b0);
                            czbVar.t();
                            czbVar.C.invalidate();
                            return true;
                        }
                    }
                }
                return true;
            }
            if (action != 1) {
                if (action == 2) {
                    if (czbVar.i) {
                        if (czbVar.j) {
                            czbVar.N();
                        } else {
                            czbVar.M();
                        }
                        if (czbVar.W == null) {
                            return czbVar.i;
                        }
                        int i2 = (int) (x + czbVar.f);
                        int i3 = (int) (y + czbVar.g);
                        boolean O = czbVar.O(i2, i3);
                        if (czbVar.W != null) {
                            if (czbVar.j) {
                                czbVar.h(czbVar.u, nl2Var, false);
                            } else {
                                czbVar.h(czbVar.v, nl2Var, false);
                            }
                            if (((Layout) nl2Var.d) != null) {
                                float f5 = nl2Var.b;
                                xyb xybVar = czbVar.W;
                                int[] k3 = czbVar.k();
                                int i4 = i3 - k3[1];
                                int i5 = i2 - k3[0];
                                boolean z3 = czbVar.E != null;
                                boolean z4 = z3 && y - czbVar.m > czbVar.F.getMeasuredHeight() - czbVar.n() && (czbVar.j0 || czbVar.Z || czbVar.W.getBottom() > czbVar.F.getMeasuredHeight() - czbVar.n());
                                if (z3) {
                                    if (y < czbVar.o() + ((View) czbVar.F.getParent()).getTop() && (czbVar.Z || czbVar.W.getTop() < czbVar.o())) {
                                        z = true;
                                        if (!z4 || z) {
                                            if (!czbVar.N) {
                                                czbVar.N = true;
                                                bm.g3(nybVar);
                                            }
                                            czbVar.O = z4;
                                            if (z4) {
                                                f = -czbVar.W.getTop();
                                                f2 = czbVar.g;
                                            } else {
                                                f = czbVar.F.getMeasuredHeight() - czbVar.W.getTop();
                                                f2 = czbVar.g;
                                            }
                                            i4 = (int) (f + f2);
                                        } else if (czbVar.N) {
                                            czbVar.N = false;
                                            bm.r(nybVar);
                                        }
                                        j = czbVar.j(i5, i4, czbVar.a, czbVar.b, czbVar.W, false);
                                        if (j >= 0) {
                                            if (czbVar.R) {
                                                if (!O) {
                                                    if (j < czbVar.u) {
                                                        czbVar.R = false;
                                                        czbVar.j = true;
                                                        czbVar.t();
                                                    } else if (j > czbVar.v) {
                                                        czbVar.R = false;
                                                        czbVar.j = false;
                                                        czbVar.t();
                                                    }
                                                }
                                            }
                                            if (czbVar.j) {
                                                if (czbVar.u != j && czbVar.b(j)) {
                                                    CharSequence r = czbVar.r(czbVar.W, false);
                                                    czbVar.h(j, nl2Var, false);
                                                    Layout layout = (Layout) nl2Var.d;
                                                    czbVar.h(czbVar.u, nl2Var, false);
                                                    Layout layout2 = (Layout) nl2Var.d;
                                                    if (layout != null && layout2 != null) {
                                                        int i6 = j;
                                                        while (true) {
                                                            int i7 = i6 - 1;
                                                            if (i7 < 0 || !czb.x(r.charAt(i7))) {
                                                                break;
                                                            }
                                                            i6--;
                                                        }
                                                        int lineForOffset = layout2.getLineForOffset(i6);
                                                        int lineForOffset2 = layout2.getLineForOffset(czbVar.u);
                                                        int lineForOffset3 = layout2.getLineForOffset(j);
                                                        if (O || layout != layout2 || (lineForOffset3 != layout2.getLineForOffset(czbVar.u) && lineForOffset3 == lineForOffset)) {
                                                            czbVar.z(j, i6, O, czbVar.a0.b, f5, xybVar);
                                                            bm.b4(czbVar.C);
                                                            czbVar.v();
                                                        } else if (-1 == layout2.getParagraphDirection(layout2.getLineForOffset(j)) || layout2.isRtlCharAt(j) || lineForOffset != lineForOffset2 || lineForOffset3 != lineForOffset) {
                                                            czbVar.u = j;
                                                            int i8 = czbVar.v;
                                                            if (j > i8) {
                                                                czbVar.v = j;
                                                                czbVar.u = i8;
                                                                czbVar.j = false;
                                                            }
                                                            bm.b4(czbVar.C);
                                                            czbVar.v();
                                                        } else {
                                                            int i9 = j;
                                                            while (true) {
                                                                int i10 = i9 + 1;
                                                                if (i10 >= r.length() || !czb.x(r.charAt(i10))) {
                                                                    break;
                                                                }
                                                                i9 = i10;
                                                            }
                                                            int abs = Math.abs(j - i6);
                                                            int abs2 = Math.abs(j - i9);
                                                            if (czbVar.y) {
                                                                czbVar.y = i >= 0;
                                                            }
                                                            int i11 = j - 1;
                                                            boolean z5 = i11 > 0 && czb.x(r.charAt(i11));
                                                            if (j >= r.length()) {
                                                                j = r.length();
                                                                charAt = '\n';
                                                            } else {
                                                                charAt = r.charAt(j);
                                                            }
                                                            if (czbVar.u >= r.length()) {
                                                                czbVar.u = r.length();
                                                                charAt2 = '\n';
                                                            } else {
                                                                charAt2 = r.charAt(czbVar.u);
                                                            }
                                                            int i12 = czbVar.u;
                                                            if ((j < i12 && abs < abs2) || ((j > i12 && i < 0) || !czb.x(charAt) || ((czb.x(charAt2) && !czbVar.y) || j == 0 || !z5 || charAt2 == '\n'))) {
                                                                if (!czbVar.y || j != 1) {
                                                                    if (j >= czbVar.u || !czb.x(charAt) || ((czb.x(charAt2) && !czbVar.y) || charAt2 == '\n')) {
                                                                        czbVar.u = j;
                                                                        i6 = j;
                                                                    } else {
                                                                        czbVar.u = i6;
                                                                        czbVar.y = true;
                                                                    }
                                                                    int i13 = czbVar.v;
                                                                    if (i6 > i13) {
                                                                        czbVar.v = i6;
                                                                        czbVar.u = i13;
                                                                        czbVar.j = false;
                                                                    }
                                                                    bm.b4(czbVar.C);
                                                                    czbVar.v();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                czbVar.E();
                                            } else {
                                                if (j != czbVar.v && czbVar.b(j)) {
                                                    CharSequence r2 = czbVar.r(czbVar.W, false);
                                                    int i14 = j;
                                                    while (i14 < r2.length() && czb.x(r2.charAt(i14))) {
                                                        i14++;
                                                    }
                                                    czbVar.h(j, nl2Var, false);
                                                    Layout layout3 = (Layout) nl2Var.d;
                                                    czbVar.h(czbVar.v, nl2Var, false);
                                                    Layout layout4 = (Layout) nl2Var.d;
                                                    if (layout3 != null && layout4 != null) {
                                                        if (j > r2.length()) {
                                                            j = r2.length();
                                                        }
                                                        int lineForOffset4 = layout4.getLineForOffset(i14);
                                                        int lineForOffset5 = layout4.getLineForOffset(czbVar.v);
                                                        int lineForOffset6 = layout4.getLineForOffset(j);
                                                        if (O || layout3 != layout4 || (lineForOffset6 != layout4.getLineForOffset(czbVar.v) && lineForOffset6 == lineForOffset4)) {
                                                            czbVar.z(j, i14, O, czbVar.a0.b, f5, xybVar);
                                                            bm.b4(czbVar.C);
                                                            czbVar.v();
                                                        } else if (-1 == layout4.getParagraphDirection(layout4.getLineForOffset(j)) || layout4.isRtlCharAt(j) || lineForOffset5 != lineForOffset4 || lineForOffset6 != lineForOffset4) {
                                                            czbVar.v = j;
                                                            int i15 = czbVar.u;
                                                            if (i15 > j) {
                                                                czbVar.v = i15;
                                                                czbVar.u = j;
                                                                czbVar.j = true;
                                                            }
                                                            bm.b4(czbVar.C);
                                                            czbVar.v();
                                                        } else {
                                                            int i16 = j;
                                                            while (true) {
                                                                int i17 = i16 - 1;
                                                                if (i17 < 0 || !czb.x(r2.charAt(i17))) {
                                                                    break;
                                                                }
                                                                i16--;
                                                            }
                                                            int abs3 = Math.abs(j - i14);
                                                            int abs4 = Math.abs(j - i16);
                                                            int i18 = j - 1;
                                                            boolean z6 = i18 > 0 && czb.x(r2.charAt(i18));
                                                            if (czbVar.y) {
                                                                czbVar.y = i <= 0;
                                                            }
                                                            int i19 = czbVar.v;
                                                            if (i19 > 0 && czb.x(r2.charAt(i19 - 1))) {
                                                                z2 = true;
                                                            }
                                                            int i20 = czbVar.v;
                                                            if ((j > i20 && abs3 <= abs4) || ((j < i20 && i > 0) || !z6 || (z2 && !czbVar.y))) {
                                                                if (j <= i20 || !z6 || (z2 && !czbVar.y)) {
                                                                    czbVar.v = j;
                                                                    i14 = j;
                                                                } else {
                                                                    czbVar.v = i14;
                                                                    czbVar.y = true;
                                                                }
                                                                int i21 = czbVar.u;
                                                                if (i21 > i14) {
                                                                    czbVar.v = i21;
                                                                    czbVar.u = i14;
                                                                    czbVar.j = true;
                                                                }
                                                                bm.b4(czbVar.C);
                                                                czbVar.v();
                                                            }
                                                        }
                                                    }
                                                }
                                                czbVar.E();
                                            }
                                        }
                                        czbVar.T(czbVar.b0);
                                    }
                                }
                                z = false;
                                if (z4) {
                                }
                                if (!czbVar.N) {
                                }
                                czbVar.O = z4;
                                if (z4) {
                                }
                                i4 = (int) (f + f2);
                                j = czbVar.j(i5, i4, czbVar.a, czbVar.b, czbVar.W, false);
                                if (j >= 0) {
                                }
                                czbVar.T(czbVar.b0);
                            }
                        }
                        return true;
                    }
                }
                return czbVar.i;
            }
            czbVar.u();
            if (czbVar.i && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            czbVar.i = false;
            czbVar.R = false;
            czbVar.k = false;
            if (czbVar.w()) {
                czbVar.C.invalidate();
                bm.r(eybVar);
                bm.g3(eybVar);
                czbVar.S();
            }
            if (czbVar.N) {
                czbVar.N = false;
                bm.r(nybVar);
            }
            return czbVar.i;
        }
        return false;
    }
}
