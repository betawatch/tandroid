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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class swb extends View {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    Path e;
    public final ArrayList f;
    public float h;
    public float n;
    public final /* synthetic */ twb r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public swb(twb twbVar, Context context) {
        super(context);
        this.r = twbVar;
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
        twb twbVar = this.r;
        if (twbVar.w() && !twbVar.i) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
                this.d = System.currentTimeMillis();
            } else if (action == 1 && System.currentTimeMillis() - this.d < 200 && n4f.b((int) this.b, (int) this.c, (int) motionEvent.getX(), (int) motionEvent.getY()) < twbVar.m) {
                twbVar.J(motionEvent.getRawX(), motionEvent.getRawY());
                twbVar.t();
                twbVar.e(false);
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
        twb twbVar = this.r;
        if (!twbVar.i0 || (viewGroup = twbVar.F) == null) {
            return;
        }
        viewGroup.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [android.view.View, swb] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        fub fubVar;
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
        twb twbVar = this.r;
        fub fubVar2 = twbVar.m0;
        OvershootInterpolator overshootInterpolator = twbVar.c0;
        RectF rectF = twbVar.S;
        RectF rectF2 = twbVar.T;
        nl2 nl2Var = twbVar.a0;
        if (twbVar.w()) {
            int M = bm.M(22.0f);
            int i3 = twbVar.x;
            twbVar.M();
            owb owbVar = twbVar.W;
            Paint paint = this.a;
            if (owbVar != null) {
                canvas.save();
                int[] k = twbVar.k();
                f = 2.0f;
                float f3 = k[1] + twbVar.b;
                c = 1;
                float f4 = k[0] + twbVar.a;
                canvas.translate(f4, f3);
                owb owbVar2 = twbVar.W;
                f2 = 8.0f;
                bb7 messageObject = owbVar2 instanceof yd2 ? ((yd2) owbVar2).getMessageObject() : null;
                if (messageObject == null || !messageObject.Q3()) {
                    paint.setColor(twbVar.s(eyb.gg));
                } else {
                    paint.setColor(twbVar.s(eyb.Hc));
                }
                int length = twbVar.r(twbVar.W, false).length();
                int i4 = twbVar.v;
                if (i4 >= 0 && i4 <= length) {
                    twbVar.h(i4, nl2Var, false);
                    Layout layout = (Layout) nl2Var.d;
                    if (layout != null) {
                        boolean z3 = false;
                        int i5 = twbVar.v - nl2Var.a;
                        int length2 = layout.getText().length();
                        if (i5 > length2) {
                            i5 = length2;
                        }
                        int lineForOffset = layout.getLineForOffset(i5);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i5);
                        fubVar = fubVar2;
                        int lineBottom = (int) (layout.getLineBottom(lineForOffset) + nl2Var.b);
                        float f5 = primaryHorizontal + nl2Var.c;
                        Rect rect = (Rect) nl2Var.e;
                        if (rect != null) {
                            f5 = rect.right - twbVar.a;
                            lineBottom = rect.bottom - twbVar.b;
                            isRtlCharAt2 = false;
                        } else {
                            isRtlCharAt2 = layout.isRtlCharAt(twbVar.v);
                        }
                        float f6 = lineBottom;
                        float f7 = f3 + f6;
                        if (f7 <= twbVar.d0 + i3 || f7 >= twbVar.F.getMeasuredHeight()) {
                            i = i3;
                            rectF2.setEmpty();
                            z = z3;
                        } else if (isRtlCharAt2) {
                            i = i3;
                            canvas.save();
                            float f8 = M;
                            canvas.translate(f5 - f8, f6);
                            float interpolation = overshootInterpolator.getInterpolation(twbVar.V);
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
                            float interpolation2 = overshootInterpolator.getInterpolation(twbVar.V);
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
                fubVar = fubVar2;
                i = i3;
                z = false;
                i2 = z ? 1 : 0;
                z2 = z;
                canvas.restore();
                r19 = z2;
            } else {
                fubVar = fubVar2;
                i = i3;
                c = 1;
                r19 = 0;
                f = 2.0f;
                f2 = 8.0f;
                i2 = 0;
            }
            twbVar.N();
            if (twbVar.W != null) {
                canvas.save();
                int[] k2 = twbVar.k();
                float f14 = k2[c] + twbVar.b;
                float f15 = k2[r19] + twbVar.a;
                canvas.translate(f15, f14);
                boolean z4 = r19;
                int length3 = twbVar.r(twbVar.W, z4).length();
                int i6 = twbVar.u;
                if (i6 >= 0 && i6 <= length3) {
                    twbVar.h(i6, nl2Var, z4);
                    Layout layout2 = (Layout) nl2Var.d;
                    if (layout2 != null) {
                        int i7 = twbVar.u - nl2Var.a;
                        int lineForOffset2 = layout2.getLineForOffset(i7);
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(i7);
                        int lineBottom2 = (int) (layout2.getLineBottom(lineForOffset2) + nl2Var.b);
                        float f16 = primaryHorizontal2 + nl2Var.c;
                        Rect rect2 = (Rect) nl2Var.e;
                        if (rect2 != null) {
                            f16 = rect2.left - twbVar.a;
                            lineBottom2 = rect2.bottom - twbVar.b;
                            isRtlCharAt = false;
                        } else {
                            isRtlCharAt = layout2.isRtlCharAt(twbVar.u);
                        }
                        float f17 = lineBottom2;
                        float f18 = f14 + f17;
                        if (f18 <= i + twbVar.d0 || f18 >= twbVar.F.getMeasuredHeight()) {
                            if (f18 > 0.0f && f18 - twbVar.l() < twbVar.F.getMeasuredHeight()) {
                                i2++;
                            }
                            rectF.setEmpty();
                        } else if (isRtlCharAt) {
                            canvas.save();
                            canvas.translate(f16, f17);
                            float interpolation3 = overshootInterpolator.getInterpolation(twbVar.V);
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
                            float interpolation4 = overshootInterpolator.getInterpolation(twbVar.V);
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
            if (i2 != 0 && twbVar.i) {
                if (!twbVar.j) {
                    twbVar.M();
                }
                twbVar.T(twbVar.b0);
                if (twbVar.I != twbVar.H || twbVar.L != twbVar.K) {
                    invalidate();
                }
            }
            if (!twbVar.Q) {
                bm.r(fubVar);
                bm.f3(fubVar);
            }
            ap4 ap4Var = twbVar.Y;
            if (ap4Var != null) {
                ap4Var.invalidateContentRect();
                ap4 ap4Var2 = twbVar.Y;
                if (ap4Var2 != null) {
                    ap4Var2.c();
                }
            }
            if (twbVar.k) {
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
        twb twbVar = this.r;
        fub fubVar = twbVar.m0;
        ewb ewbVar = twbVar.e0;
        nl2 nl2Var = twbVar.a0;
        boolean z2 = false;
        if (twbVar.w()) {
            if (motionEvent.getPointerCount() > 1) {
                return twbVar.i;
            }
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int i = twbVar.b0 - x;
            twbVar.b0 = x;
            int action = motionEvent.getAction();
            if (action == 0) {
                if (!twbVar.i) {
                    float f3 = x;
                    float f4 = y;
                    if (twbVar.S.contains(f3, f4)) {
                        twbVar.N();
                        if (twbVar.W != null) {
                            twbVar.i = true;
                            twbVar.j = true;
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A = twbVar.A(twbVar.u);
                            float l = twbVar.l() / 2;
                            int[] k = twbVar.k();
                            if (twbVar.h0) {
                                twbVar.f = ((A[0] + twbVar.a) + k[0]) - x;
                            } else {
                                twbVar.f = 0.0f;
                            }
                            twbVar.g = (((A[1] + twbVar.b) + k[1]) - y) - l;
                            twbVar.t();
                            twbVar.C.invalidate();
                            return true;
                        }
                    } else {
                        if (!twbVar.T.contains(f3, f4)) {
                            twbVar.i = false;
                            twbVar.e = true;
                            return twbVar.i;
                        }
                        twbVar.M();
                        if (twbVar.W != null) {
                            twbVar.i = true;
                            twbVar.j = false;
                            ViewParent parent3 = getParent();
                            if (parent3 != null) {
                                parent3.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A2 = twbVar.A(twbVar.v);
                            float l2 = twbVar.l() / 2;
                            int[] k2 = twbVar.k();
                            twbVar.f = ((A2[0] + twbVar.a) + k2[0]) - x;
                            twbVar.g = (((A2[1] + twbVar.b) + k2[1]) - y) - l2;
                            twbVar.T(twbVar.b0);
                            twbVar.t();
                            twbVar.C.invalidate();
                            return true;
                        }
                    }
                }
                return true;
            }
            if (action != 1) {
                if (action == 2) {
                    if (twbVar.i) {
                        if (twbVar.j) {
                            twbVar.N();
                        } else {
                            twbVar.M();
                        }
                        if (twbVar.W == null) {
                            return twbVar.i;
                        }
                        int i2 = (int) (x + twbVar.f);
                        int i3 = (int) (y + twbVar.g);
                        boolean O = twbVar.O(i2, i3);
                        if (twbVar.W != null) {
                            if (twbVar.j) {
                                twbVar.h(twbVar.u, nl2Var, false);
                            } else {
                                twbVar.h(twbVar.v, nl2Var, false);
                            }
                            if (((Layout) nl2Var.d) != null) {
                                float f5 = nl2Var.b;
                                owb owbVar = twbVar.W;
                                int[] k3 = twbVar.k();
                                int i4 = i3 - k3[1];
                                int i5 = i2 - k3[0];
                                boolean z3 = twbVar.E != null;
                                boolean z4 = z3 && y - twbVar.m > twbVar.F.getMeasuredHeight() - twbVar.n() && (twbVar.j0 || twbVar.Z || twbVar.W.getBottom() > twbVar.F.getMeasuredHeight() - twbVar.n());
                                if (z3) {
                                    if (y < twbVar.o() + ((View) twbVar.F.getParent()).getTop() && (twbVar.Z || twbVar.W.getTop() < twbVar.o())) {
                                        z = true;
                                        if (!z4 || z) {
                                            if (!twbVar.N) {
                                                twbVar.N = true;
                                                bm.f3(ewbVar);
                                            }
                                            twbVar.O = z4;
                                            if (z4) {
                                                f = -twbVar.W.getTop();
                                                f2 = twbVar.g;
                                            } else {
                                                f = twbVar.F.getMeasuredHeight() - twbVar.W.getTop();
                                                f2 = twbVar.g;
                                            }
                                            i4 = (int) (f + f2);
                                        } else if (twbVar.N) {
                                            twbVar.N = false;
                                            bm.r(ewbVar);
                                        }
                                        j = twbVar.j(i5, i4, twbVar.a, twbVar.b, twbVar.W, false);
                                        if (j >= 0) {
                                            if (twbVar.R) {
                                                if (!O) {
                                                    if (j < twbVar.u) {
                                                        twbVar.R = false;
                                                        twbVar.j = true;
                                                        twbVar.t();
                                                    } else if (j > twbVar.v) {
                                                        twbVar.R = false;
                                                        twbVar.j = false;
                                                        twbVar.t();
                                                    }
                                                }
                                            }
                                            if (twbVar.j) {
                                                if (twbVar.u != j && twbVar.b(j)) {
                                                    CharSequence r = twbVar.r(twbVar.W, false);
                                                    twbVar.h(j, nl2Var, false);
                                                    Layout layout = (Layout) nl2Var.d;
                                                    twbVar.h(twbVar.u, nl2Var, false);
                                                    Layout layout2 = (Layout) nl2Var.d;
                                                    if (layout != null && layout2 != null) {
                                                        int i6 = j;
                                                        while (true) {
                                                            int i7 = i6 - 1;
                                                            if (i7 < 0 || !twb.x(r.charAt(i7))) {
                                                                break;
                                                            }
                                                            i6--;
                                                        }
                                                        int lineForOffset = layout2.getLineForOffset(i6);
                                                        int lineForOffset2 = layout2.getLineForOffset(twbVar.u);
                                                        int lineForOffset3 = layout2.getLineForOffset(j);
                                                        if (O || layout != layout2 || (lineForOffset3 != layout2.getLineForOffset(twbVar.u) && lineForOffset3 == lineForOffset)) {
                                                            twbVar.z(j, i6, O, twbVar.a0.b, f5, owbVar);
                                                            bm.Z3(twbVar.C);
                                                            twbVar.v();
                                                        } else if (-1 == layout2.getParagraphDirection(layout2.getLineForOffset(j)) || layout2.isRtlCharAt(j) || lineForOffset != lineForOffset2 || lineForOffset3 != lineForOffset) {
                                                            twbVar.u = j;
                                                            int i8 = twbVar.v;
                                                            if (j > i8) {
                                                                twbVar.v = j;
                                                                twbVar.u = i8;
                                                                twbVar.j = false;
                                                            }
                                                            bm.Z3(twbVar.C);
                                                            twbVar.v();
                                                        } else {
                                                            int i9 = j;
                                                            while (true) {
                                                                int i10 = i9 + 1;
                                                                if (i10 >= r.length() || !twb.x(r.charAt(i10))) {
                                                                    break;
                                                                }
                                                                i9 = i10;
                                                            }
                                                            int abs = Math.abs(j - i6);
                                                            int abs2 = Math.abs(j - i9);
                                                            if (twbVar.y) {
                                                                twbVar.y = i >= 0;
                                                            }
                                                            int i11 = j - 1;
                                                            boolean z5 = i11 > 0 && twb.x(r.charAt(i11));
                                                            if (j >= r.length()) {
                                                                j = r.length();
                                                                charAt = '\n';
                                                            } else {
                                                                charAt = r.charAt(j);
                                                            }
                                                            if (twbVar.u >= r.length()) {
                                                                twbVar.u = r.length();
                                                                charAt2 = '\n';
                                                            } else {
                                                                charAt2 = r.charAt(twbVar.u);
                                                            }
                                                            int i12 = twbVar.u;
                                                            if ((j < i12 && abs < abs2) || ((j > i12 && i < 0) || !twb.x(charAt) || ((twb.x(charAt2) && !twbVar.y) || j == 0 || !z5 || charAt2 == '\n'))) {
                                                                if (!twbVar.y || j != 1) {
                                                                    if (j >= twbVar.u || !twb.x(charAt) || ((twb.x(charAt2) && !twbVar.y) || charAt2 == '\n')) {
                                                                        twbVar.u = j;
                                                                        i6 = j;
                                                                    } else {
                                                                        twbVar.u = i6;
                                                                        twbVar.y = true;
                                                                    }
                                                                    int i13 = twbVar.v;
                                                                    if (i6 > i13) {
                                                                        twbVar.v = i6;
                                                                        twbVar.u = i13;
                                                                        twbVar.j = false;
                                                                    }
                                                                    bm.Z3(twbVar.C);
                                                                    twbVar.v();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                twbVar.E();
                                            } else {
                                                if (j != twbVar.v && twbVar.b(j)) {
                                                    CharSequence r2 = twbVar.r(twbVar.W, false);
                                                    int i14 = j;
                                                    while (i14 < r2.length() && twb.x(r2.charAt(i14))) {
                                                        i14++;
                                                    }
                                                    twbVar.h(j, nl2Var, false);
                                                    Layout layout3 = (Layout) nl2Var.d;
                                                    twbVar.h(twbVar.v, nl2Var, false);
                                                    Layout layout4 = (Layout) nl2Var.d;
                                                    if (layout3 != null && layout4 != null) {
                                                        if (j > r2.length()) {
                                                            j = r2.length();
                                                        }
                                                        int lineForOffset4 = layout4.getLineForOffset(i14);
                                                        int lineForOffset5 = layout4.getLineForOffset(twbVar.v);
                                                        int lineForOffset6 = layout4.getLineForOffset(j);
                                                        if (O || layout3 != layout4 || (lineForOffset6 != layout4.getLineForOffset(twbVar.v) && lineForOffset6 == lineForOffset4)) {
                                                            twbVar.z(j, i14, O, twbVar.a0.b, f5, owbVar);
                                                            bm.Z3(twbVar.C);
                                                            twbVar.v();
                                                        } else if (-1 == layout4.getParagraphDirection(layout4.getLineForOffset(j)) || layout4.isRtlCharAt(j) || lineForOffset5 != lineForOffset4 || lineForOffset6 != lineForOffset4) {
                                                            twbVar.v = j;
                                                            int i15 = twbVar.u;
                                                            if (i15 > j) {
                                                                twbVar.v = i15;
                                                                twbVar.u = j;
                                                                twbVar.j = true;
                                                            }
                                                            bm.Z3(twbVar.C);
                                                            twbVar.v();
                                                        } else {
                                                            int i16 = j;
                                                            while (true) {
                                                                int i17 = i16 - 1;
                                                                if (i17 < 0 || !twb.x(r2.charAt(i17))) {
                                                                    break;
                                                                }
                                                                i16--;
                                                            }
                                                            int abs3 = Math.abs(j - i14);
                                                            int abs4 = Math.abs(j - i16);
                                                            int i18 = j - 1;
                                                            boolean z6 = i18 > 0 && twb.x(r2.charAt(i18));
                                                            if (twbVar.y) {
                                                                twbVar.y = i <= 0;
                                                            }
                                                            int i19 = twbVar.v;
                                                            if (i19 > 0 && twb.x(r2.charAt(i19 - 1))) {
                                                                z2 = true;
                                                            }
                                                            int i20 = twbVar.v;
                                                            if ((j > i20 && abs3 <= abs4) || ((j < i20 && i > 0) || !z6 || (z2 && !twbVar.y))) {
                                                                if (j <= i20 || !z6 || (z2 && !twbVar.y)) {
                                                                    twbVar.v = j;
                                                                    i14 = j;
                                                                } else {
                                                                    twbVar.v = i14;
                                                                    twbVar.y = true;
                                                                }
                                                                int i21 = twbVar.u;
                                                                if (i21 > i14) {
                                                                    twbVar.v = i21;
                                                                    twbVar.u = i14;
                                                                    twbVar.j = true;
                                                                }
                                                                bm.Z3(twbVar.C);
                                                                twbVar.v();
                                                            }
                                                        }
                                                    }
                                                }
                                                twbVar.E();
                                            }
                                        }
                                        twbVar.T(twbVar.b0);
                                    }
                                }
                                z = false;
                                if (z4) {
                                }
                                if (!twbVar.N) {
                                }
                                twbVar.O = z4;
                                if (z4) {
                                }
                                i4 = (int) (f + f2);
                                j = twbVar.j(i5, i4, twbVar.a, twbVar.b, twbVar.W, false);
                                if (j >= 0) {
                                }
                                twbVar.T(twbVar.b0);
                            }
                        }
                        return true;
                    }
                }
                return twbVar.i;
            }
            twbVar.u();
            if (twbVar.i && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            twbVar.i = false;
            twbVar.R = false;
            twbVar.k = false;
            if (twbVar.w()) {
                twbVar.C.invalidate();
                bm.r(fubVar);
                bm.f3(fubVar);
                twbVar.S();
            }
            if (twbVar.N) {
                twbVar.N = false;
                bm.r(ewbVar);
            }
            return twbVar.i;
        }
        return false;
    }
}
