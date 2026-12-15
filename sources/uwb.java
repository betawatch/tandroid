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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class uwb extends View {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    Path e;
    public final ArrayList f;
    public float h;
    public float n;
    public final /* synthetic */ vwb r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uwb(vwb vwbVar, Context context) {
        super(context);
        this.r = vwbVar;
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
        vwb vwbVar = this.r;
        if (vwbVar.w() && !vwbVar.i) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
                this.d = System.currentTimeMillis();
            } else if (action == 1 && System.currentTimeMillis() - this.d < 200 && p4f.b((int) this.b, (int) this.c, (int) motionEvent.getX(), (int) motionEvent.getY()) < vwbVar.m) {
                vwbVar.J(motionEvent.getRawX(), motionEvent.getRawY());
                vwbVar.t();
                vwbVar.e(false);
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
        vwb vwbVar = this.r;
        if (!vwbVar.i0 || (viewGroup = vwbVar.F) == null) {
            return;
        }
        viewGroup.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [android.view.View, uwb] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        wrb wrbVar;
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
        vwb vwbVar = this.r;
        wrb wrbVar2 = vwbVar.m0;
        OvershootInterpolator overshootInterpolator = vwbVar.c0;
        RectF rectF = vwbVar.S;
        RectF rectF2 = vwbVar.T;
        nl2 nl2Var = vwbVar.a0;
        if (vwbVar.w()) {
            int M = bm.M(22.0f);
            int i3 = vwbVar.x;
            vwbVar.M();
            qwb qwbVar = vwbVar.W;
            Paint paint = this.a;
            if (qwbVar != null) {
                canvas.save();
                int[] k = vwbVar.k();
                f = 2.0f;
                float f3 = k[1] + vwbVar.b;
                c = 1;
                float f4 = k[0] + vwbVar.a;
                canvas.translate(f4, f3);
                qwb qwbVar2 = vwbVar.W;
                f2 = 8.0f;
                db7 messageObject = qwbVar2 instanceof yd2 ? ((yd2) qwbVar2).getMessageObject() : null;
                if (messageObject == null || !messageObject.Q3()) {
                    paint.setColor(vwbVar.s(gyb.gg));
                } else {
                    paint.setColor(vwbVar.s(gyb.Hc));
                }
                int length = vwbVar.r(vwbVar.W, false).length();
                int i4 = vwbVar.v;
                if (i4 >= 0 && i4 <= length) {
                    vwbVar.h(i4, nl2Var, false);
                    Layout layout = (Layout) nl2Var.d;
                    if (layout != null) {
                        boolean z3 = false;
                        int i5 = vwbVar.v - nl2Var.a;
                        int length2 = layout.getText().length();
                        if (i5 > length2) {
                            i5 = length2;
                        }
                        int lineForOffset = layout.getLineForOffset(i5);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i5);
                        wrbVar = wrbVar2;
                        int lineBottom = (int) (layout.getLineBottom(lineForOffset) + nl2Var.b);
                        float f5 = primaryHorizontal + nl2Var.c;
                        Rect rect = (Rect) nl2Var.e;
                        if (rect != null) {
                            f5 = rect.right - vwbVar.a;
                            lineBottom = rect.bottom - vwbVar.b;
                            isRtlCharAt2 = false;
                        } else {
                            isRtlCharAt2 = layout.isRtlCharAt(vwbVar.v);
                        }
                        float f6 = lineBottom;
                        float f7 = f3 + f6;
                        if (f7 <= vwbVar.d0 + i3 || f7 >= vwbVar.F.getMeasuredHeight()) {
                            i = i3;
                            rectF2.setEmpty();
                            z = z3;
                        } else if (isRtlCharAt2) {
                            i = i3;
                            canvas.save();
                            float f8 = M;
                            canvas.translate(f5 - f8, f6);
                            float interpolation = overshootInterpolator.getInterpolation(vwbVar.V);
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
                            float interpolation2 = overshootInterpolator.getInterpolation(vwbVar.V);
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
                wrbVar = wrbVar2;
                i = i3;
                z = false;
                i2 = z ? 1 : 0;
                z2 = z;
                canvas.restore();
                r19 = z2;
            } else {
                wrbVar = wrbVar2;
                i = i3;
                c = 1;
                r19 = 0;
                f = 2.0f;
                f2 = 8.0f;
                i2 = 0;
            }
            vwbVar.N();
            if (vwbVar.W != null) {
                canvas.save();
                int[] k2 = vwbVar.k();
                float f14 = k2[c] + vwbVar.b;
                float f15 = k2[r19] + vwbVar.a;
                canvas.translate(f15, f14);
                boolean z4 = r19;
                int length3 = vwbVar.r(vwbVar.W, z4).length();
                int i6 = vwbVar.u;
                if (i6 >= 0 && i6 <= length3) {
                    vwbVar.h(i6, nl2Var, z4);
                    Layout layout2 = (Layout) nl2Var.d;
                    if (layout2 != null) {
                        int i7 = vwbVar.u - nl2Var.a;
                        int lineForOffset2 = layout2.getLineForOffset(i7);
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(i7);
                        int lineBottom2 = (int) (layout2.getLineBottom(lineForOffset2) + nl2Var.b);
                        float f16 = primaryHorizontal2 + nl2Var.c;
                        Rect rect2 = (Rect) nl2Var.e;
                        if (rect2 != null) {
                            f16 = rect2.left - vwbVar.a;
                            lineBottom2 = rect2.bottom - vwbVar.b;
                            isRtlCharAt = false;
                        } else {
                            isRtlCharAt = layout2.isRtlCharAt(vwbVar.u);
                        }
                        float f17 = lineBottom2;
                        float f18 = f14 + f17;
                        if (f18 <= i + vwbVar.d0 || f18 >= vwbVar.F.getMeasuredHeight()) {
                            if (f18 > 0.0f && f18 - vwbVar.l() < vwbVar.F.getMeasuredHeight()) {
                                i2++;
                            }
                            rectF.setEmpty();
                        } else if (isRtlCharAt) {
                            canvas.save();
                            canvas.translate(f16, f17);
                            float interpolation3 = overshootInterpolator.getInterpolation(vwbVar.V);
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
                            float interpolation4 = overshootInterpolator.getInterpolation(vwbVar.V);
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
            if (i2 != 0 && vwbVar.i) {
                if (!vwbVar.j) {
                    vwbVar.M();
                }
                vwbVar.T(vwbVar.b0);
                if (vwbVar.I != vwbVar.H || vwbVar.L != vwbVar.K) {
                    invalidate();
                }
            }
            if (!vwbVar.Q) {
                bm.r(wrbVar);
                bm.f3(wrbVar);
            }
            ap4 ap4Var = vwbVar.Y;
            if (ap4Var != null) {
                ap4Var.invalidateContentRect();
                ap4 ap4Var2 = vwbVar.Y;
                if (ap4Var2 != null) {
                    ap4Var2.c();
                }
            }
            if (vwbVar.k) {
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
        vwb vwbVar = this.r;
        wrb wrbVar = vwbVar.m0;
        gwb gwbVar = vwbVar.e0;
        nl2 nl2Var = vwbVar.a0;
        boolean z2 = false;
        if (vwbVar.w()) {
            if (motionEvent.getPointerCount() > 1) {
                return vwbVar.i;
            }
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int i = vwbVar.b0 - x;
            vwbVar.b0 = x;
            int action = motionEvent.getAction();
            if (action == 0) {
                if (!vwbVar.i) {
                    float f3 = x;
                    float f4 = y;
                    if (vwbVar.S.contains(f3, f4)) {
                        vwbVar.N();
                        if (vwbVar.W != null) {
                            vwbVar.i = true;
                            vwbVar.j = true;
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A = vwbVar.A(vwbVar.u);
                            float l = vwbVar.l() / 2;
                            int[] k = vwbVar.k();
                            if (vwbVar.h0) {
                                vwbVar.f = ((A[0] + vwbVar.a) + k[0]) - x;
                            } else {
                                vwbVar.f = 0.0f;
                            }
                            vwbVar.g = (((A[1] + vwbVar.b) + k[1]) - y) - l;
                            vwbVar.t();
                            vwbVar.C.invalidate();
                            return true;
                        }
                    } else {
                        if (!vwbVar.T.contains(f3, f4)) {
                            vwbVar.i = false;
                            vwbVar.e = true;
                            return vwbVar.i;
                        }
                        vwbVar.M();
                        if (vwbVar.W != null) {
                            vwbVar.i = true;
                            vwbVar.j = false;
                            ViewParent parent3 = getParent();
                            if (parent3 != null) {
                                parent3.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A2 = vwbVar.A(vwbVar.v);
                            float l2 = vwbVar.l() / 2;
                            int[] k2 = vwbVar.k();
                            vwbVar.f = ((A2[0] + vwbVar.a) + k2[0]) - x;
                            vwbVar.g = (((A2[1] + vwbVar.b) + k2[1]) - y) - l2;
                            vwbVar.T(vwbVar.b0);
                            vwbVar.t();
                            vwbVar.C.invalidate();
                            return true;
                        }
                    }
                }
                return true;
            }
            if (action != 1) {
                if (action == 2) {
                    if (vwbVar.i) {
                        if (vwbVar.j) {
                            vwbVar.N();
                        } else {
                            vwbVar.M();
                        }
                        if (vwbVar.W == null) {
                            return vwbVar.i;
                        }
                        int i2 = (int) (x + vwbVar.f);
                        int i3 = (int) (y + vwbVar.g);
                        boolean O = vwbVar.O(i2, i3);
                        if (vwbVar.W != null) {
                            if (vwbVar.j) {
                                vwbVar.h(vwbVar.u, nl2Var, false);
                            } else {
                                vwbVar.h(vwbVar.v, nl2Var, false);
                            }
                            if (((Layout) nl2Var.d) != null) {
                                float f5 = nl2Var.b;
                                qwb qwbVar = vwbVar.W;
                                int[] k3 = vwbVar.k();
                                int i4 = i3 - k3[1];
                                int i5 = i2 - k3[0];
                                boolean z3 = vwbVar.E != null;
                                boolean z4 = z3 && y - vwbVar.m > vwbVar.F.getMeasuredHeight() - vwbVar.n() && (vwbVar.j0 || vwbVar.Z || vwbVar.W.getBottom() > vwbVar.F.getMeasuredHeight() - vwbVar.n());
                                if (z3) {
                                    if (y < vwbVar.o() + ((View) vwbVar.F.getParent()).getTop() && (vwbVar.Z || vwbVar.W.getTop() < vwbVar.o())) {
                                        z = true;
                                        if (!z4 || z) {
                                            if (!vwbVar.N) {
                                                vwbVar.N = true;
                                                bm.f3(gwbVar);
                                            }
                                            vwbVar.O = z4;
                                            if (z4) {
                                                f = -vwbVar.W.getTop();
                                                f2 = vwbVar.g;
                                            } else {
                                                f = vwbVar.F.getMeasuredHeight() - vwbVar.W.getTop();
                                                f2 = vwbVar.g;
                                            }
                                            i4 = (int) (f + f2);
                                        } else if (vwbVar.N) {
                                            vwbVar.N = false;
                                            bm.r(gwbVar);
                                        }
                                        j = vwbVar.j(i5, i4, vwbVar.a, vwbVar.b, vwbVar.W, false);
                                        if (j >= 0) {
                                            if (vwbVar.R) {
                                                if (!O) {
                                                    if (j < vwbVar.u) {
                                                        vwbVar.R = false;
                                                        vwbVar.j = true;
                                                        vwbVar.t();
                                                    } else if (j > vwbVar.v) {
                                                        vwbVar.R = false;
                                                        vwbVar.j = false;
                                                        vwbVar.t();
                                                    }
                                                }
                                            }
                                            if (vwbVar.j) {
                                                if (vwbVar.u != j && vwbVar.b(j)) {
                                                    CharSequence r = vwbVar.r(vwbVar.W, false);
                                                    vwbVar.h(j, nl2Var, false);
                                                    Layout layout = (Layout) nl2Var.d;
                                                    vwbVar.h(vwbVar.u, nl2Var, false);
                                                    Layout layout2 = (Layout) nl2Var.d;
                                                    if (layout != null && layout2 != null) {
                                                        int i6 = j;
                                                        while (true) {
                                                            int i7 = i6 - 1;
                                                            if (i7 < 0 || !vwb.x(r.charAt(i7))) {
                                                                break;
                                                            }
                                                            i6--;
                                                        }
                                                        int lineForOffset = layout2.getLineForOffset(i6);
                                                        int lineForOffset2 = layout2.getLineForOffset(vwbVar.u);
                                                        int lineForOffset3 = layout2.getLineForOffset(j);
                                                        if (O || layout != layout2 || (lineForOffset3 != layout2.getLineForOffset(vwbVar.u) && lineForOffset3 == lineForOffset)) {
                                                            vwbVar.z(j, i6, O, vwbVar.a0.b, f5, qwbVar);
                                                            bm.Z3(vwbVar.C);
                                                            vwbVar.v();
                                                        } else if (-1 == layout2.getParagraphDirection(layout2.getLineForOffset(j)) || layout2.isRtlCharAt(j) || lineForOffset != lineForOffset2 || lineForOffset3 != lineForOffset) {
                                                            vwbVar.u = j;
                                                            int i8 = vwbVar.v;
                                                            if (j > i8) {
                                                                vwbVar.v = j;
                                                                vwbVar.u = i8;
                                                                vwbVar.j = false;
                                                            }
                                                            bm.Z3(vwbVar.C);
                                                            vwbVar.v();
                                                        } else {
                                                            int i9 = j;
                                                            while (true) {
                                                                int i10 = i9 + 1;
                                                                if (i10 >= r.length() || !vwb.x(r.charAt(i10))) {
                                                                    break;
                                                                }
                                                                i9 = i10;
                                                            }
                                                            int abs = Math.abs(j - i6);
                                                            int abs2 = Math.abs(j - i9);
                                                            if (vwbVar.y) {
                                                                vwbVar.y = i >= 0;
                                                            }
                                                            int i11 = j - 1;
                                                            boolean z5 = i11 > 0 && vwb.x(r.charAt(i11));
                                                            if (j >= r.length()) {
                                                                j = r.length();
                                                                charAt = '\n';
                                                            } else {
                                                                charAt = r.charAt(j);
                                                            }
                                                            if (vwbVar.u >= r.length()) {
                                                                vwbVar.u = r.length();
                                                                charAt2 = '\n';
                                                            } else {
                                                                charAt2 = r.charAt(vwbVar.u);
                                                            }
                                                            int i12 = vwbVar.u;
                                                            if ((j < i12 && abs < abs2) || ((j > i12 && i < 0) || !vwb.x(charAt) || ((vwb.x(charAt2) && !vwbVar.y) || j == 0 || !z5 || charAt2 == '\n'))) {
                                                                if (!vwbVar.y || j != 1) {
                                                                    if (j >= vwbVar.u || !vwb.x(charAt) || ((vwb.x(charAt2) && !vwbVar.y) || charAt2 == '\n')) {
                                                                        vwbVar.u = j;
                                                                        i6 = j;
                                                                    } else {
                                                                        vwbVar.u = i6;
                                                                        vwbVar.y = true;
                                                                    }
                                                                    int i13 = vwbVar.v;
                                                                    if (i6 > i13) {
                                                                        vwbVar.v = i6;
                                                                        vwbVar.u = i13;
                                                                        vwbVar.j = false;
                                                                    }
                                                                    bm.Z3(vwbVar.C);
                                                                    vwbVar.v();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                vwbVar.E();
                                            } else {
                                                if (j != vwbVar.v && vwbVar.b(j)) {
                                                    CharSequence r2 = vwbVar.r(vwbVar.W, false);
                                                    int i14 = j;
                                                    while (i14 < r2.length() && vwb.x(r2.charAt(i14))) {
                                                        i14++;
                                                    }
                                                    vwbVar.h(j, nl2Var, false);
                                                    Layout layout3 = (Layout) nl2Var.d;
                                                    vwbVar.h(vwbVar.v, nl2Var, false);
                                                    Layout layout4 = (Layout) nl2Var.d;
                                                    if (layout3 != null && layout4 != null) {
                                                        if (j > r2.length()) {
                                                            j = r2.length();
                                                        }
                                                        int lineForOffset4 = layout4.getLineForOffset(i14);
                                                        int lineForOffset5 = layout4.getLineForOffset(vwbVar.v);
                                                        int lineForOffset6 = layout4.getLineForOffset(j);
                                                        if (O || layout3 != layout4 || (lineForOffset6 != layout4.getLineForOffset(vwbVar.v) && lineForOffset6 == lineForOffset4)) {
                                                            vwbVar.z(j, i14, O, vwbVar.a0.b, f5, qwbVar);
                                                            bm.Z3(vwbVar.C);
                                                            vwbVar.v();
                                                        } else if (-1 == layout4.getParagraphDirection(layout4.getLineForOffset(j)) || layout4.isRtlCharAt(j) || lineForOffset5 != lineForOffset4 || lineForOffset6 != lineForOffset4) {
                                                            vwbVar.v = j;
                                                            int i15 = vwbVar.u;
                                                            if (i15 > j) {
                                                                vwbVar.v = i15;
                                                                vwbVar.u = j;
                                                                vwbVar.j = true;
                                                            }
                                                            bm.Z3(vwbVar.C);
                                                            vwbVar.v();
                                                        } else {
                                                            int i16 = j;
                                                            while (true) {
                                                                int i17 = i16 - 1;
                                                                if (i17 < 0 || !vwb.x(r2.charAt(i17))) {
                                                                    break;
                                                                }
                                                                i16--;
                                                            }
                                                            int abs3 = Math.abs(j - i14);
                                                            int abs4 = Math.abs(j - i16);
                                                            int i18 = j - 1;
                                                            boolean z6 = i18 > 0 && vwb.x(r2.charAt(i18));
                                                            if (vwbVar.y) {
                                                                vwbVar.y = i <= 0;
                                                            }
                                                            int i19 = vwbVar.v;
                                                            if (i19 > 0 && vwb.x(r2.charAt(i19 - 1))) {
                                                                z2 = true;
                                                            }
                                                            int i20 = vwbVar.v;
                                                            if ((j > i20 && abs3 <= abs4) || ((j < i20 && i > 0) || !z6 || (z2 && !vwbVar.y))) {
                                                                if (j <= i20 || !z6 || (z2 && !vwbVar.y)) {
                                                                    vwbVar.v = j;
                                                                    i14 = j;
                                                                } else {
                                                                    vwbVar.v = i14;
                                                                    vwbVar.y = true;
                                                                }
                                                                int i21 = vwbVar.u;
                                                                if (i21 > i14) {
                                                                    vwbVar.v = i21;
                                                                    vwbVar.u = i14;
                                                                    vwbVar.j = true;
                                                                }
                                                                bm.Z3(vwbVar.C);
                                                                vwbVar.v();
                                                            }
                                                        }
                                                    }
                                                }
                                                vwbVar.E();
                                            }
                                        }
                                        vwbVar.T(vwbVar.b0);
                                    }
                                }
                                z = false;
                                if (z4) {
                                }
                                if (!vwbVar.N) {
                                }
                                vwbVar.O = z4;
                                if (z4) {
                                }
                                i4 = (int) (f + f2);
                                j = vwbVar.j(i5, i4, vwbVar.a, vwbVar.b, vwbVar.W, false);
                                if (j >= 0) {
                                }
                                vwbVar.T(vwbVar.b0);
                            }
                        }
                        return true;
                    }
                }
                return vwbVar.i;
            }
            vwbVar.u();
            if (vwbVar.i && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            vwbVar.i = false;
            vwbVar.R = false;
            vwbVar.k = false;
            if (vwbVar.w()) {
                vwbVar.C.invalidate();
                bm.r(wrbVar);
                bm.f3(wrbVar);
                vwbVar.S();
            }
            if (vwbVar.N) {
                vwbVar.N = false;
                bm.r(gwbVar);
            }
            return vwbVar.i;
        }
        return false;
    }
}
