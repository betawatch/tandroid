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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bqd extends View {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    Path e;
    public final ArrayList f;
    public float h;
    public float n;
    public final /* synthetic */ cqd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bqd(cqd cqdVar, Context context) {
        super(context);
        this.r = cqdVar;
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
        cqd cqdVar = this.r;
        if (cqdVar.w() && !cqdVar.i) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
                this.d = System.currentTimeMillis();
            } else if (action == 1 && System.currentTimeMillis() - this.d < 200 && w0h.b((int) this.b, (int) this.c, (int) motionEvent.getX(), (int) motionEvent.getY()) < cqdVar.m) {
                cqdVar.J(motionEvent.getRawX(), motionEvent.getRawY());
                cqdVar.t();
                cqdVar.e(false);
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
        cqd cqdVar = this.r;
        if (!cqdVar.i0 || (viewGroup = cqdVar.F) == null) {
            return;
        }
        viewGroup.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [android.view.View, bqd] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        oub oubVar;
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
        cqd cqdVar = this.r;
        oub oubVar2 = cqdVar.m0;
        OvershootInterpolator overshootInterpolator = cqdVar.c0;
        RectF rectF = cqdVar.S;
        RectF rectF2 = cqdVar.T;
        ln2 ln2Var = cqdVar.a0;
        if (cqdVar.w()) {
            int M = an.M(22.0f);
            int i3 = cqdVar.x;
            cqdVar.M();
            xpd xpdVar = cqdVar.W;
            Paint paint = this.a;
            if (xpdVar != null) {
                canvas.save();
                int[] k = cqdVar.k();
                f = 2.0f;
                float f3 = k[1] + cqdVar.b;
                c = 1;
                float f4 = k[0] + cqdVar.a;
                canvas.translate(f4, f3);
                xpd xpdVar2 = cqdVar.W;
                f2 = 8.0f;
                vh7 messageObject = xpdVar2 instanceof wf2 ? ((wf2) xpdVar2).getMessageObject() : null;
                if (messageObject == null || !messageObject.a4()) {
                    paint.setColor(cqdVar.s(ord.gg));
                } else {
                    paint.setColor(cqdVar.s(ord.Hc));
                }
                int length = cqdVar.r(cqdVar.W, false).length();
                int i4 = cqdVar.v;
                if (i4 >= 0 && i4 <= length) {
                    cqdVar.h(i4, ln2Var, false);
                    Layout layout = (Layout) ln2Var.d;
                    if (layout != null) {
                        boolean z3 = false;
                        int i5 = cqdVar.v - ln2Var.a;
                        int length2 = layout.getText().length();
                        if (i5 > length2) {
                            i5 = length2;
                        }
                        int lineForOffset = layout.getLineForOffset(i5);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i5);
                        oubVar = oubVar2;
                        int lineBottom = (int) (layout.getLineBottom(lineForOffset) + ln2Var.b);
                        float f5 = primaryHorizontal + ln2Var.c;
                        Rect rect = (Rect) ln2Var.e;
                        if (rect != null) {
                            f5 = rect.right - cqdVar.a;
                            lineBottom = rect.bottom - cqdVar.b;
                            isRtlCharAt2 = false;
                        } else {
                            isRtlCharAt2 = layout.isRtlCharAt(cqdVar.v);
                        }
                        float f6 = lineBottom;
                        float f7 = f3 + f6;
                        if (f7 <= cqdVar.d0 + i3 || f7 >= cqdVar.F.getMeasuredHeight()) {
                            i = i3;
                            rectF2.setEmpty();
                            z = z3;
                        } else if (isRtlCharAt2) {
                            i = i3;
                            canvas.save();
                            float f8 = M;
                            canvas.translate(f5 - f8, f6);
                            float interpolation = overshootInterpolator.getInterpolation(cqdVar.V);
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
                            rectF2.inset(-an.M(8.0f), -an.M(8.0f));
                            z = z3;
                        } else {
                            canvas.save();
                            canvas.translate(f5, f6);
                            float interpolation2 = overshootInterpolator.getInterpolation(cqdVar.V);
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
                            rectF2.inset(-an.M(8.0f), -an.M(8.0f));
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
                oubVar = oubVar2;
                i = i3;
                z = false;
                i2 = z ? 1 : 0;
                z2 = z;
                canvas.restore();
                r19 = z2;
            } else {
                oubVar = oubVar2;
                i = i3;
                c = 1;
                r19 = 0;
                f = 2.0f;
                f2 = 8.0f;
                i2 = 0;
            }
            cqdVar.N();
            if (cqdVar.W != null) {
                canvas.save();
                int[] k2 = cqdVar.k();
                float f14 = k2[c] + cqdVar.b;
                float f15 = k2[r19] + cqdVar.a;
                canvas.translate(f15, f14);
                boolean z4 = r19;
                int length3 = cqdVar.r(cqdVar.W, z4).length();
                int i6 = cqdVar.u;
                if (i6 >= 0 && i6 <= length3) {
                    cqdVar.h(i6, ln2Var, z4);
                    Layout layout2 = (Layout) ln2Var.d;
                    if (layout2 != null) {
                        int i7 = cqdVar.u - ln2Var.a;
                        int lineForOffset2 = layout2.getLineForOffset(i7);
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(i7);
                        int lineBottom2 = (int) (layout2.getLineBottom(lineForOffset2) + ln2Var.b);
                        float f16 = primaryHorizontal2 + ln2Var.c;
                        Rect rect2 = (Rect) ln2Var.e;
                        if (rect2 != null) {
                            f16 = rect2.left - cqdVar.a;
                            lineBottom2 = rect2.bottom - cqdVar.b;
                            isRtlCharAt = false;
                        } else {
                            isRtlCharAt = layout2.isRtlCharAt(cqdVar.u);
                        }
                        float f17 = lineBottom2;
                        float f18 = f14 + f17;
                        if (f18 <= i + cqdVar.d0 || f18 >= cqdVar.F.getMeasuredHeight()) {
                            if (f18 > 0.0f && f18 - cqdVar.l() < cqdVar.F.getMeasuredHeight()) {
                                i2++;
                            }
                            rectF.setEmpty();
                        } else if (isRtlCharAt) {
                            canvas.save();
                            canvas.translate(f16, f17);
                            float interpolation3 = overshootInterpolator.getInterpolation(cqdVar.V);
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
                            rectF.inset(-an.M(f2), -an.M(f2));
                        } else {
                            canvas.save();
                            float f22 = M;
                            canvas.translate(f16 - f22, f17);
                            float interpolation4 = overshootInterpolator.getInterpolation(cqdVar.V);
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
                            rectF.inset(-an.M(f2), -an.M(f2));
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
            if (i2 != 0 && cqdVar.i) {
                if (!cqdVar.j) {
                    cqdVar.M();
                }
                cqdVar.T(cqdVar.b0);
                if (cqdVar.I != cqdVar.H || cqdVar.L != cqdVar.K) {
                    invalidate();
                }
            }
            if (!cqdVar.Q) {
                an.r(oubVar);
                an.h3(oubVar);
            }
            rt4 rt4Var = cqdVar.Y;
            if (rt4Var != null) {
                rt4Var.invalidateContentRect();
                rt4 rt4Var2 = cqdVar.Y;
                if (rt4Var2 != null) {
                    rt4Var2.c();
                }
            }
            if (cqdVar.k) {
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
        cqd cqdVar = this.r;
        oub oubVar = cqdVar.m0;
        npd npdVar = cqdVar.e0;
        ln2 ln2Var = cqdVar.a0;
        boolean z2 = false;
        if (cqdVar.w()) {
            if (motionEvent.getPointerCount() > 1) {
                return cqdVar.i;
            }
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int i = cqdVar.b0 - x;
            cqdVar.b0 = x;
            int action = motionEvent.getAction();
            if (action == 0) {
                if (!cqdVar.i) {
                    float f3 = x;
                    float f4 = y;
                    if (cqdVar.S.contains(f3, f4)) {
                        cqdVar.N();
                        if (cqdVar.W != null) {
                            cqdVar.i = true;
                            cqdVar.j = true;
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A = cqdVar.A(cqdVar.u);
                            float l = cqdVar.l() / 2;
                            int[] k = cqdVar.k();
                            if (cqdVar.h0) {
                                cqdVar.f = ((A[0] + cqdVar.a) + k[0]) - x;
                            } else {
                                cqdVar.f = 0.0f;
                            }
                            cqdVar.g = (((A[1] + cqdVar.b) + k[1]) - y) - l;
                            cqdVar.t();
                            cqdVar.C.invalidate();
                            return true;
                        }
                    } else {
                        if (!cqdVar.T.contains(f3, f4)) {
                            cqdVar.i = false;
                            cqdVar.e = true;
                            return cqdVar.i;
                        }
                        cqdVar.M();
                        if (cqdVar.W != null) {
                            cqdVar.i = true;
                            cqdVar.j = false;
                            ViewParent parent3 = getParent();
                            if (parent3 != null) {
                                parent3.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A2 = cqdVar.A(cqdVar.v);
                            float l2 = cqdVar.l() / 2;
                            int[] k2 = cqdVar.k();
                            cqdVar.f = ((A2[0] + cqdVar.a) + k2[0]) - x;
                            cqdVar.g = (((A2[1] + cqdVar.b) + k2[1]) - y) - l2;
                            cqdVar.T(cqdVar.b0);
                            cqdVar.t();
                            cqdVar.C.invalidate();
                            return true;
                        }
                    }
                }
                return true;
            }
            if (action != 1) {
                if (action == 2) {
                    if (cqdVar.i) {
                        if (cqdVar.j) {
                            cqdVar.N();
                        } else {
                            cqdVar.M();
                        }
                        if (cqdVar.W == null) {
                            return cqdVar.i;
                        }
                        int i2 = (int) (x + cqdVar.f);
                        int i3 = (int) (y + cqdVar.g);
                        boolean O = cqdVar.O(i2, i3);
                        if (cqdVar.W != null) {
                            if (cqdVar.j) {
                                cqdVar.h(cqdVar.u, ln2Var, false);
                            } else {
                                cqdVar.h(cqdVar.v, ln2Var, false);
                            }
                            if (((Layout) ln2Var.d) != null) {
                                float f5 = ln2Var.b;
                                xpd xpdVar = cqdVar.W;
                                int[] k3 = cqdVar.k();
                                int i4 = i3 - k3[1];
                                int i5 = i2 - k3[0];
                                boolean z3 = cqdVar.E != null;
                                boolean z4 = z3 && y - cqdVar.m > cqdVar.F.getMeasuredHeight() - cqdVar.n() && (cqdVar.j0 || cqdVar.Z || cqdVar.W.getBottom() > cqdVar.F.getMeasuredHeight() - cqdVar.n());
                                if (z3) {
                                    if (y < cqdVar.o() + ((View) cqdVar.F.getParent()).getTop() && (cqdVar.Z || cqdVar.W.getTop() < cqdVar.o())) {
                                        z = true;
                                        if (!z4 || z) {
                                            if (!cqdVar.N) {
                                                cqdVar.N = true;
                                                an.h3(npdVar);
                                            }
                                            cqdVar.O = z4;
                                            if (z4) {
                                                f = -cqdVar.W.getTop();
                                                f2 = cqdVar.g;
                                            } else {
                                                f = cqdVar.F.getMeasuredHeight() - cqdVar.W.getTop();
                                                f2 = cqdVar.g;
                                            }
                                            i4 = (int) (f + f2);
                                        } else if (cqdVar.N) {
                                            cqdVar.N = false;
                                            an.r(npdVar);
                                        }
                                        j = cqdVar.j(i5, i4, cqdVar.a, cqdVar.b, cqdVar.W, false);
                                        if (j >= 0) {
                                            if (cqdVar.R) {
                                                if (!O) {
                                                    if (j < cqdVar.u) {
                                                        cqdVar.R = false;
                                                        cqdVar.j = true;
                                                        cqdVar.t();
                                                    } else if (j > cqdVar.v) {
                                                        cqdVar.R = false;
                                                        cqdVar.j = false;
                                                        cqdVar.t();
                                                    }
                                                }
                                            }
                                            if (cqdVar.j) {
                                                if (cqdVar.u != j && cqdVar.b(j)) {
                                                    CharSequence r = cqdVar.r(cqdVar.W, false);
                                                    cqdVar.h(j, ln2Var, false);
                                                    Layout layout = (Layout) ln2Var.d;
                                                    cqdVar.h(cqdVar.u, ln2Var, false);
                                                    Layout layout2 = (Layout) ln2Var.d;
                                                    if (layout != null && layout2 != null) {
                                                        int i6 = j;
                                                        while (true) {
                                                            int i7 = i6 - 1;
                                                            if (i7 < 0 || !cqd.x(r.charAt(i7))) {
                                                                break;
                                                            }
                                                            i6--;
                                                        }
                                                        int lineForOffset = layout2.getLineForOffset(i6);
                                                        int lineForOffset2 = layout2.getLineForOffset(cqdVar.u);
                                                        int lineForOffset3 = layout2.getLineForOffset(j);
                                                        if (O || layout != layout2 || (lineForOffset3 != layout2.getLineForOffset(cqdVar.u) && lineForOffset3 == lineForOffset)) {
                                                            cqdVar.z(j, i6, O, cqdVar.a0.b, f5, xpdVar);
                                                            an.c4(cqdVar.C);
                                                            cqdVar.v();
                                                        } else if (-1 == layout2.getParagraphDirection(layout2.getLineForOffset(j)) || layout2.isRtlCharAt(j) || lineForOffset != lineForOffset2 || lineForOffset3 != lineForOffset) {
                                                            cqdVar.u = j;
                                                            int i8 = cqdVar.v;
                                                            if (j > i8) {
                                                                cqdVar.v = j;
                                                                cqdVar.u = i8;
                                                                cqdVar.j = false;
                                                            }
                                                            an.c4(cqdVar.C);
                                                            cqdVar.v();
                                                        } else {
                                                            int i9 = j;
                                                            while (true) {
                                                                int i10 = i9 + 1;
                                                                if (i10 >= r.length() || !cqd.x(r.charAt(i10))) {
                                                                    break;
                                                                }
                                                                i9 = i10;
                                                            }
                                                            int abs = Math.abs(j - i6);
                                                            int abs2 = Math.abs(j - i9);
                                                            if (cqdVar.y) {
                                                                cqdVar.y = i >= 0;
                                                            }
                                                            int i11 = j - 1;
                                                            boolean z5 = i11 > 0 && cqd.x(r.charAt(i11));
                                                            if (j >= r.length()) {
                                                                j = r.length();
                                                                charAt = '\n';
                                                            } else {
                                                                charAt = r.charAt(j);
                                                            }
                                                            if (cqdVar.u >= r.length()) {
                                                                cqdVar.u = r.length();
                                                                charAt2 = '\n';
                                                            } else {
                                                                charAt2 = r.charAt(cqdVar.u);
                                                            }
                                                            int i12 = cqdVar.u;
                                                            if ((j < i12 && abs < abs2) || ((j > i12 && i < 0) || !cqd.x(charAt) || ((cqd.x(charAt2) && !cqdVar.y) || j == 0 || !z5 || charAt2 == '\n'))) {
                                                                if (!cqdVar.y || j != 1) {
                                                                    if (j >= cqdVar.u || !cqd.x(charAt) || ((cqd.x(charAt2) && !cqdVar.y) || charAt2 == '\n')) {
                                                                        cqdVar.u = j;
                                                                        i6 = j;
                                                                    } else {
                                                                        cqdVar.u = i6;
                                                                        cqdVar.y = true;
                                                                    }
                                                                    int i13 = cqdVar.v;
                                                                    if (i6 > i13) {
                                                                        cqdVar.v = i6;
                                                                        cqdVar.u = i13;
                                                                        cqdVar.j = false;
                                                                    }
                                                                    an.c4(cqdVar.C);
                                                                    cqdVar.v();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                cqdVar.E();
                                            } else {
                                                if (j != cqdVar.v && cqdVar.b(j)) {
                                                    CharSequence r2 = cqdVar.r(cqdVar.W, false);
                                                    int i14 = j;
                                                    while (i14 < r2.length() && cqd.x(r2.charAt(i14))) {
                                                        i14++;
                                                    }
                                                    cqdVar.h(j, ln2Var, false);
                                                    Layout layout3 = (Layout) ln2Var.d;
                                                    cqdVar.h(cqdVar.v, ln2Var, false);
                                                    Layout layout4 = (Layout) ln2Var.d;
                                                    if (layout3 != null && layout4 != null) {
                                                        if (j > r2.length()) {
                                                            j = r2.length();
                                                        }
                                                        int lineForOffset4 = layout4.getLineForOffset(i14);
                                                        int lineForOffset5 = layout4.getLineForOffset(cqdVar.v);
                                                        int lineForOffset6 = layout4.getLineForOffset(j);
                                                        if (O || layout3 != layout4 || (lineForOffset6 != layout4.getLineForOffset(cqdVar.v) && lineForOffset6 == lineForOffset4)) {
                                                            cqdVar.z(j, i14, O, cqdVar.a0.b, f5, xpdVar);
                                                            an.c4(cqdVar.C);
                                                            cqdVar.v();
                                                        } else if (-1 == layout4.getParagraphDirection(layout4.getLineForOffset(j)) || layout4.isRtlCharAt(j) || lineForOffset5 != lineForOffset4 || lineForOffset6 != lineForOffset4) {
                                                            cqdVar.v = j;
                                                            int i15 = cqdVar.u;
                                                            if (i15 > j) {
                                                                cqdVar.v = i15;
                                                                cqdVar.u = j;
                                                                cqdVar.j = true;
                                                            }
                                                            an.c4(cqdVar.C);
                                                            cqdVar.v();
                                                        } else {
                                                            int i16 = j;
                                                            while (true) {
                                                                int i17 = i16 - 1;
                                                                if (i17 < 0 || !cqd.x(r2.charAt(i17))) {
                                                                    break;
                                                                }
                                                                i16--;
                                                            }
                                                            int abs3 = Math.abs(j - i14);
                                                            int abs4 = Math.abs(j - i16);
                                                            int i18 = j - 1;
                                                            boolean z6 = i18 > 0 && cqd.x(r2.charAt(i18));
                                                            if (cqdVar.y) {
                                                                cqdVar.y = i <= 0;
                                                            }
                                                            int i19 = cqdVar.v;
                                                            if (i19 > 0 && cqd.x(r2.charAt(i19 - 1))) {
                                                                z2 = true;
                                                            }
                                                            int i20 = cqdVar.v;
                                                            if ((j > i20 && abs3 <= abs4) || ((j < i20 && i > 0) || !z6 || (z2 && !cqdVar.y))) {
                                                                if (j <= i20 || !z6 || (z2 && !cqdVar.y)) {
                                                                    cqdVar.v = j;
                                                                    i14 = j;
                                                                } else {
                                                                    cqdVar.v = i14;
                                                                    cqdVar.y = true;
                                                                }
                                                                int i21 = cqdVar.u;
                                                                if (i21 > i14) {
                                                                    cqdVar.v = i21;
                                                                    cqdVar.u = i14;
                                                                    cqdVar.j = true;
                                                                }
                                                                an.c4(cqdVar.C);
                                                                cqdVar.v();
                                                            }
                                                        }
                                                    }
                                                }
                                                cqdVar.E();
                                            }
                                        }
                                        cqdVar.T(cqdVar.b0);
                                    }
                                }
                                z = false;
                                if (z4) {
                                }
                                if (!cqdVar.N) {
                                }
                                cqdVar.O = z4;
                                if (z4) {
                                }
                                i4 = (int) (f + f2);
                                j = cqdVar.j(i5, i4, cqdVar.a, cqdVar.b, cqdVar.W, false);
                                if (j >= 0) {
                                }
                                cqdVar.T(cqdVar.b0);
                            }
                        }
                        return true;
                    }
                }
                return cqdVar.i;
            }
            cqdVar.u();
            if (cqdVar.i && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            cqdVar.i = false;
            cqdVar.R = false;
            cqdVar.k = false;
            if (cqdVar.w()) {
                cqdVar.C.invalidate();
                an.r(oubVar);
                an.h3(oubVar);
                cqdVar.S();
            }
            if (cqdVar.N) {
                cqdVar.N = false;
                an.r(npdVar);
            }
            return cqdVar.i;
        }
        return false;
    }
}
