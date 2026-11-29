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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class npb extends View {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    Path e;
    public final ArrayList f;
    public float h;
    public float n;
    public final /* synthetic */ opb r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public npb(opb opbVar, Context context) {
        super(context);
        this.r = opbVar;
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
        opb opbVar = this.r;
        if (opbVar.w() && !opbVar.i) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
                this.d = System.currentTimeMillis();
            } else if (action == 1 && System.currentTimeMillis() - this.d < 200 && nwe.b((int) this.b, (int) this.c, (int) motionEvent.getX(), (int) motionEvent.getY()) < opbVar.m) {
                opbVar.J(motionEvent.getRawX(), motionEvent.getRawY());
                opbVar.t();
                opbVar.e(false);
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
        opb opbVar = this.r;
        if (!opbVar.i0 || (viewGroup = opbVar.F) == null) {
            return;
        }
        viewGroup.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [android.view.View, npb] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        bab babVar;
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
        opb opbVar = this.r;
        bab babVar2 = opbVar.m0;
        OvershootInterpolator overshootInterpolator = opbVar.c0;
        RectF rectF = opbVar.S;
        RectF rectF2 = opbVar.T;
        kk2 kk2Var = opbVar.a0;
        if (opbVar.w()) {
            int L = hm.L(22.0f);
            int i3 = opbVar.x;
            opbVar.M();
            jpb jpbVar = opbVar.W;
            Paint paint = this.a;
            if (jpbVar != null) {
                canvas.save();
                int[] k = opbVar.k();
                f = 2.0f;
                float f3 = k[1] + opbVar.b;
                c = 1;
                float f4 = k[0] + opbVar.a;
                canvas.translate(f4, f3);
                jpb jpbVar2 = opbVar.W;
                f2 = 8.0f;
                s67 messageObject = jpbVar2 instanceof bd2 ? ((bd2) jpbVar2).getMessageObject() : null;
                if (messageObject == null || !messageObject.O3()) {
                    paint.setColor(opbVar.s(brb.mg));
                } else {
                    paint.setColor(opbVar.s(brb.Nc));
                }
                int length = opbVar.r(opbVar.W, false).length();
                int i4 = opbVar.v;
                if (i4 >= 0 && i4 <= length) {
                    opbVar.h(i4, kk2Var, false);
                    Layout layout = (Layout) kk2Var.d;
                    if (layout != null) {
                        boolean z3 = false;
                        int i5 = opbVar.v - kk2Var.a;
                        int length2 = layout.getText().length();
                        if (i5 > length2) {
                            i5 = length2;
                        }
                        int lineForOffset = layout.getLineForOffset(i5);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i5);
                        babVar = babVar2;
                        int lineBottom = (int) (layout.getLineBottom(lineForOffset) + kk2Var.b);
                        float f5 = primaryHorizontal + kk2Var.c;
                        Rect rect = (Rect) kk2Var.e;
                        if (rect != null) {
                            f5 = rect.right - opbVar.a;
                            lineBottom = rect.bottom - opbVar.b;
                            isRtlCharAt2 = false;
                        } else {
                            isRtlCharAt2 = layout.isRtlCharAt(opbVar.v);
                        }
                        float f6 = lineBottom;
                        float f7 = f3 + f6;
                        if (f7 <= opbVar.d0 + i3 || f7 >= opbVar.F.getMeasuredHeight()) {
                            i = i3;
                            rectF2.setEmpty();
                            z = z3;
                        } else if (isRtlCharAt2) {
                            i = i3;
                            canvas.save();
                            float f8 = L;
                            canvas.translate(f5 - f8, f6);
                            float interpolation = overshootInterpolator.getInterpolation(opbVar.V);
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
                            rectF2.inset(-hm.L(8.0f), -hm.L(8.0f));
                            z = z3;
                        } else {
                            canvas.save();
                            canvas.translate(f5, f6);
                            float interpolation2 = overshootInterpolator.getInterpolation(opbVar.V);
                            float f11 = L;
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
                            rectF2.inset(-hm.L(8.0f), -hm.L(8.0f));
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
                babVar = babVar2;
                i = i3;
                z = false;
                i2 = z ? 1 : 0;
                z2 = z;
                canvas.restore();
                r19 = z2;
            } else {
                babVar = babVar2;
                i = i3;
                c = 1;
                r19 = 0;
                f = 2.0f;
                f2 = 8.0f;
                i2 = 0;
            }
            opbVar.N();
            if (opbVar.W != null) {
                canvas.save();
                int[] k2 = opbVar.k();
                float f14 = k2[c] + opbVar.b;
                float f15 = k2[r19] + opbVar.a;
                canvas.translate(f15, f14);
                boolean z4 = r19;
                int length3 = opbVar.r(opbVar.W, z4).length();
                int i6 = opbVar.u;
                if (i6 >= 0 && i6 <= length3) {
                    opbVar.h(i6, kk2Var, z4);
                    Layout layout2 = (Layout) kk2Var.d;
                    if (layout2 != null) {
                        int i7 = opbVar.u - kk2Var.a;
                        int lineForOffset2 = layout2.getLineForOffset(i7);
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(i7);
                        int lineBottom2 = (int) (layout2.getLineBottom(lineForOffset2) + kk2Var.b);
                        float f16 = primaryHorizontal2 + kk2Var.c;
                        Rect rect2 = (Rect) kk2Var.e;
                        if (rect2 != null) {
                            f16 = rect2.left - opbVar.a;
                            lineBottom2 = rect2.bottom - opbVar.b;
                            isRtlCharAt = false;
                        } else {
                            isRtlCharAt = layout2.isRtlCharAt(opbVar.u);
                        }
                        float f17 = lineBottom2;
                        float f18 = f14 + f17;
                        if (f18 <= i + opbVar.d0 || f18 >= opbVar.F.getMeasuredHeight()) {
                            if (f18 > 0.0f && f18 - opbVar.l() < opbVar.F.getMeasuredHeight()) {
                                i2++;
                            }
                            rectF.setEmpty();
                        } else if (isRtlCharAt) {
                            canvas.save();
                            canvas.translate(f16, f17);
                            float interpolation3 = overshootInterpolator.getInterpolation(opbVar.V);
                            float f19 = L;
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
                            rectF.inset(-hm.L(f2), -hm.L(f2));
                        } else {
                            canvas.save();
                            float f22 = L;
                            canvas.translate(f16 - f22, f17);
                            float interpolation4 = overshootInterpolator.getInterpolation(opbVar.V);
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
                            rectF.inset(-hm.L(f2), -hm.L(f2));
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
            if (i2 != 0 && opbVar.i) {
                if (!opbVar.j) {
                    opbVar.M();
                }
                opbVar.T(opbVar.b0);
                if (opbVar.I != opbVar.H || opbVar.L != opbVar.K) {
                    invalidate();
                }
            }
            if (!opbVar.Q) {
                hm.r(babVar);
                hm.c3(babVar);
            }
            gm4 gm4Var = opbVar.Y;
            if (gm4Var != null) {
                gm4Var.invalidateContentRect();
                gm4 gm4Var2 = opbVar.Y;
                if (gm4Var2 != null) {
                    gm4Var2.c();
                }
            }
            if (opbVar.k) {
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
        opb opbVar = this.r;
        bab babVar = opbVar.m0;
        zob zobVar = opbVar.e0;
        kk2 kk2Var = opbVar.a0;
        boolean z2 = false;
        if (opbVar.w()) {
            if (motionEvent.getPointerCount() > 1) {
                return opbVar.i;
            }
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int i = opbVar.b0 - x;
            opbVar.b0 = x;
            int action = motionEvent.getAction();
            if (action == 0) {
                if (!opbVar.i) {
                    float f3 = x;
                    float f4 = y;
                    if (opbVar.S.contains(f3, f4)) {
                        opbVar.N();
                        if (opbVar.W != null) {
                            opbVar.i = true;
                            opbVar.j = true;
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A = opbVar.A(opbVar.u);
                            float l = opbVar.l() / 2;
                            int[] k = opbVar.k();
                            if (opbVar.h0) {
                                opbVar.f = ((A[0] + opbVar.a) + k[0]) - x;
                            } else {
                                opbVar.f = 0.0f;
                            }
                            opbVar.g = (((A[1] + opbVar.b) + k[1]) - y) - l;
                            opbVar.t();
                            opbVar.C.invalidate();
                            return true;
                        }
                    } else {
                        if (!opbVar.T.contains(f3, f4)) {
                            opbVar.i = false;
                            opbVar.e = true;
                            return opbVar.i;
                        }
                        opbVar.M();
                        if (opbVar.W != null) {
                            opbVar.i = true;
                            opbVar.j = false;
                            ViewParent parent3 = getParent();
                            if (parent3 != null) {
                                parent3.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A2 = opbVar.A(opbVar.v);
                            float l2 = opbVar.l() / 2;
                            int[] k2 = opbVar.k();
                            opbVar.f = ((A2[0] + opbVar.a) + k2[0]) - x;
                            opbVar.g = (((A2[1] + opbVar.b) + k2[1]) - y) - l2;
                            opbVar.T(opbVar.b0);
                            opbVar.t();
                            opbVar.C.invalidate();
                            return true;
                        }
                    }
                }
                return true;
            }
            if (action != 1) {
                if (action == 2) {
                    if (opbVar.i) {
                        if (opbVar.j) {
                            opbVar.N();
                        } else {
                            opbVar.M();
                        }
                        if (opbVar.W == null) {
                            return opbVar.i;
                        }
                        int i2 = (int) (x + opbVar.f);
                        int i3 = (int) (y + opbVar.g);
                        boolean O = opbVar.O(i2, i3);
                        if (opbVar.W != null) {
                            if (opbVar.j) {
                                opbVar.h(opbVar.u, kk2Var, false);
                            } else {
                                opbVar.h(opbVar.v, kk2Var, false);
                            }
                            if (((Layout) kk2Var.d) != null) {
                                float f5 = kk2Var.b;
                                jpb jpbVar = opbVar.W;
                                int[] k3 = opbVar.k();
                                int i4 = i3 - k3[1];
                                int i5 = i2 - k3[0];
                                boolean z3 = opbVar.E != null;
                                boolean z4 = z3 && y - opbVar.m > opbVar.F.getMeasuredHeight() - opbVar.n() && (opbVar.j0 || opbVar.Z || opbVar.W.getBottom() > opbVar.F.getMeasuredHeight() - opbVar.n());
                                if (z3) {
                                    if (y < opbVar.o() + ((View) opbVar.F.getParent()).getTop() && (opbVar.Z || opbVar.W.getTop() < opbVar.o())) {
                                        z = true;
                                        if (!z4 || z) {
                                            if (!opbVar.N) {
                                                opbVar.N = true;
                                                hm.c3(zobVar);
                                            }
                                            opbVar.O = z4;
                                            if (z4) {
                                                f = -opbVar.W.getTop();
                                                f2 = opbVar.g;
                                            } else {
                                                f = opbVar.F.getMeasuredHeight() - opbVar.W.getTop();
                                                f2 = opbVar.g;
                                            }
                                            i4 = (int) (f + f2);
                                        } else if (opbVar.N) {
                                            opbVar.N = false;
                                            hm.r(zobVar);
                                        }
                                        j = opbVar.j(i5, i4, opbVar.a, opbVar.b, opbVar.W, false);
                                        if (j >= 0) {
                                            if (opbVar.R) {
                                                if (!O) {
                                                    if (j < opbVar.u) {
                                                        opbVar.R = false;
                                                        opbVar.j = true;
                                                        opbVar.t();
                                                    } else if (j > opbVar.v) {
                                                        opbVar.R = false;
                                                        opbVar.j = false;
                                                        opbVar.t();
                                                    }
                                                }
                                            }
                                            if (opbVar.j) {
                                                if (opbVar.u != j && opbVar.b(j)) {
                                                    CharSequence r = opbVar.r(opbVar.W, false);
                                                    opbVar.h(j, kk2Var, false);
                                                    Layout layout = (Layout) kk2Var.d;
                                                    opbVar.h(opbVar.u, kk2Var, false);
                                                    Layout layout2 = (Layout) kk2Var.d;
                                                    if (layout != null && layout2 != null) {
                                                        int i6 = j;
                                                        while (true) {
                                                            int i7 = i6 - 1;
                                                            if (i7 < 0 || !opb.x(r.charAt(i7))) {
                                                                break;
                                                            }
                                                            i6--;
                                                        }
                                                        int lineForOffset = layout2.getLineForOffset(i6);
                                                        int lineForOffset2 = layout2.getLineForOffset(opbVar.u);
                                                        int lineForOffset3 = layout2.getLineForOffset(j);
                                                        if (O || layout != layout2 || (lineForOffset3 != layout2.getLineForOffset(opbVar.u) && lineForOffset3 == lineForOffset)) {
                                                            opbVar.z(j, i6, O, opbVar.a0.b, f5, jpbVar);
                                                            hm.W3(opbVar.C);
                                                            opbVar.v();
                                                        } else if (-1 == layout2.getParagraphDirection(layout2.getLineForOffset(j)) || layout2.isRtlCharAt(j) || lineForOffset != lineForOffset2 || lineForOffset3 != lineForOffset) {
                                                            opbVar.u = j;
                                                            int i8 = opbVar.v;
                                                            if (j > i8) {
                                                                opbVar.v = j;
                                                                opbVar.u = i8;
                                                                opbVar.j = false;
                                                            }
                                                            hm.W3(opbVar.C);
                                                            opbVar.v();
                                                        } else {
                                                            int i9 = j;
                                                            while (true) {
                                                                int i10 = i9 + 1;
                                                                if (i10 >= r.length() || !opb.x(r.charAt(i10))) {
                                                                    break;
                                                                }
                                                                i9 = i10;
                                                            }
                                                            int abs = Math.abs(j - i6);
                                                            int abs2 = Math.abs(j - i9);
                                                            if (opbVar.y) {
                                                                opbVar.y = i >= 0;
                                                            }
                                                            int i11 = j - 1;
                                                            boolean z5 = i11 > 0 && opb.x(r.charAt(i11));
                                                            if (j >= r.length()) {
                                                                j = r.length();
                                                                charAt = '\n';
                                                            } else {
                                                                charAt = r.charAt(j);
                                                            }
                                                            if (opbVar.u >= r.length()) {
                                                                opbVar.u = r.length();
                                                                charAt2 = '\n';
                                                            } else {
                                                                charAt2 = r.charAt(opbVar.u);
                                                            }
                                                            int i12 = opbVar.u;
                                                            if ((j < i12 && abs < abs2) || ((j > i12 && i < 0) || !opb.x(charAt) || ((opb.x(charAt2) && !opbVar.y) || j == 0 || !z5 || charAt2 == '\n'))) {
                                                                if (!opbVar.y || j != 1) {
                                                                    if (j >= opbVar.u || !opb.x(charAt) || ((opb.x(charAt2) && !opbVar.y) || charAt2 == '\n')) {
                                                                        opbVar.u = j;
                                                                        i6 = j;
                                                                    } else {
                                                                        opbVar.u = i6;
                                                                        opbVar.y = true;
                                                                    }
                                                                    int i13 = opbVar.v;
                                                                    if (i6 > i13) {
                                                                        opbVar.v = i6;
                                                                        opbVar.u = i13;
                                                                        opbVar.j = false;
                                                                    }
                                                                    hm.W3(opbVar.C);
                                                                    opbVar.v();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                opbVar.E();
                                            } else {
                                                if (j != opbVar.v && opbVar.b(j)) {
                                                    CharSequence r2 = opbVar.r(opbVar.W, false);
                                                    int i14 = j;
                                                    while (i14 < r2.length() && opb.x(r2.charAt(i14))) {
                                                        i14++;
                                                    }
                                                    opbVar.h(j, kk2Var, false);
                                                    Layout layout3 = (Layout) kk2Var.d;
                                                    opbVar.h(opbVar.v, kk2Var, false);
                                                    Layout layout4 = (Layout) kk2Var.d;
                                                    if (layout3 != null && layout4 != null) {
                                                        if (j > r2.length()) {
                                                            j = r2.length();
                                                        }
                                                        int lineForOffset4 = layout4.getLineForOffset(i14);
                                                        int lineForOffset5 = layout4.getLineForOffset(opbVar.v);
                                                        int lineForOffset6 = layout4.getLineForOffset(j);
                                                        if (O || layout3 != layout4 || (lineForOffset6 != layout4.getLineForOffset(opbVar.v) && lineForOffset6 == lineForOffset4)) {
                                                            opbVar.z(j, i14, O, opbVar.a0.b, f5, jpbVar);
                                                            hm.W3(opbVar.C);
                                                            opbVar.v();
                                                        } else if (-1 == layout4.getParagraphDirection(layout4.getLineForOffset(j)) || layout4.isRtlCharAt(j) || lineForOffset5 != lineForOffset4 || lineForOffset6 != lineForOffset4) {
                                                            opbVar.v = j;
                                                            int i15 = opbVar.u;
                                                            if (i15 > j) {
                                                                opbVar.v = i15;
                                                                opbVar.u = j;
                                                                opbVar.j = true;
                                                            }
                                                            hm.W3(opbVar.C);
                                                            opbVar.v();
                                                        } else {
                                                            int i16 = j;
                                                            while (true) {
                                                                int i17 = i16 - 1;
                                                                if (i17 < 0 || !opb.x(r2.charAt(i17))) {
                                                                    break;
                                                                }
                                                                i16--;
                                                            }
                                                            int abs3 = Math.abs(j - i14);
                                                            int abs4 = Math.abs(j - i16);
                                                            int i18 = j - 1;
                                                            boolean z6 = i18 > 0 && opb.x(r2.charAt(i18));
                                                            if (opbVar.y) {
                                                                opbVar.y = i <= 0;
                                                            }
                                                            int i19 = opbVar.v;
                                                            if (i19 > 0 && opb.x(r2.charAt(i19 - 1))) {
                                                                z2 = true;
                                                            }
                                                            int i20 = opbVar.v;
                                                            if ((j > i20 && abs3 <= abs4) || ((j < i20 && i > 0) || !z6 || (z2 && !opbVar.y))) {
                                                                if (j <= i20 || !z6 || (z2 && !opbVar.y)) {
                                                                    opbVar.v = j;
                                                                    i14 = j;
                                                                } else {
                                                                    opbVar.v = i14;
                                                                    opbVar.y = true;
                                                                }
                                                                int i21 = opbVar.u;
                                                                if (i21 > i14) {
                                                                    opbVar.v = i21;
                                                                    opbVar.u = i14;
                                                                    opbVar.j = true;
                                                                }
                                                                hm.W3(opbVar.C);
                                                                opbVar.v();
                                                            }
                                                        }
                                                    }
                                                }
                                                opbVar.E();
                                            }
                                        }
                                        opbVar.T(opbVar.b0);
                                    }
                                }
                                z = false;
                                if (z4) {
                                }
                                if (!opbVar.N) {
                                }
                                opbVar.O = z4;
                                if (z4) {
                                }
                                i4 = (int) (f + f2);
                                j = opbVar.j(i5, i4, opbVar.a, opbVar.b, opbVar.W, false);
                                if (j >= 0) {
                                }
                                opbVar.T(opbVar.b0);
                            }
                        }
                        return true;
                    }
                }
                return opbVar.i;
            }
            opbVar.u();
            if (opbVar.i && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            opbVar.i = false;
            opbVar.R = false;
            opbVar.k = false;
            if (opbVar.w()) {
                opbVar.C.invalidate();
                hm.r(babVar);
                hm.c3(babVar);
                opbVar.S();
            }
            if (opbVar.N) {
                opbVar.N = false;
                hm.r(zobVar);
            }
            return opbVar.i;
        }
        return false;
    }
}
