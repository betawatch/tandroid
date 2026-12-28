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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class nhe extends View {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    Path e;
    public final ArrayList f;
    public float h;
    public float n;
    public final /* synthetic */ ohe r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nhe(ohe oheVar, Context context) {
        super(context);
        this.r = oheVar;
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
        ohe oheVar = this.r;
        if (oheVar.w() && !oheVar.i) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
                this.d = System.currentTimeMillis();
            } else if (action == 1 && System.currentTimeMillis() - this.d < 200 && srh.b((int) this.b, (int) this.c, (int) motionEvent.getX(), (int) motionEvent.getY()) < oheVar.m) {
                oheVar.J(motionEvent.getRawX(), motionEvent.getRawY());
                oheVar.t();
                oheVar.e(false);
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
        ohe oheVar = this.r;
        if (!oheVar.i0 || (viewGroup = oheVar.F) == null) {
            return;
        }
        viewGroup.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [android.view.View, nhe] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ghb ghbVar;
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
        ohe oheVar = this.r;
        ghb ghbVar2 = oheVar.m0;
        OvershootInterpolator overshootInterpolator = oheVar.c0;
        RectF rectF = oheVar.S;
        RectF rectF2 = oheVar.T;
        vk2 vk2Var = oheVar.a0;
        if (oheVar.w()) {
            int M = nm.M(22.0f);
            int i3 = oheVar.x;
            oheVar.M();
            jhe jheVar = oheVar.W;
            Paint paint = this.a;
            if (jheVar != null) {
                canvas.save();
                int[] k = oheVar.k();
                f = 2.0f;
                float f3 = k[1] + oheVar.b;
                c = 1;
                float f4 = k[0] + oheVar.a;
                canvas.translate(f4, f3);
                jhe jheVar2 = oheVar.W;
                f2 = 8.0f;
                xa7 messageObject = jheVar2 instanceof od2 ? ((od2) jheVar2).getMessageObject() : null;
                if (messageObject == null || !messageObject.b4()) {
                    paint.setColor(oheVar.s(aje.gg));
                } else {
                    paint.setColor(oheVar.s(aje.Hc));
                }
                int length = oheVar.r(oheVar.W, false).length();
                int i4 = oheVar.v;
                if (i4 >= 0 && i4 <= length) {
                    oheVar.h(i4, vk2Var, false);
                    Layout layout = (Layout) vk2Var.d;
                    if (layout != null) {
                        boolean z3 = false;
                        int i5 = oheVar.v - vk2Var.a;
                        int length2 = layout.getText().length();
                        if (i5 > length2) {
                            i5 = length2;
                        }
                        int lineForOffset = layout.getLineForOffset(i5);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i5);
                        ghbVar = ghbVar2;
                        int lineBottom = (int) (layout.getLineBottom(lineForOffset) + vk2Var.b);
                        float f5 = primaryHorizontal + vk2Var.c;
                        Rect rect = (Rect) vk2Var.e;
                        if (rect != null) {
                            f5 = rect.right - oheVar.a;
                            lineBottom = rect.bottom - oheVar.b;
                            isRtlCharAt2 = false;
                        } else {
                            isRtlCharAt2 = layout.isRtlCharAt(oheVar.v);
                        }
                        float f6 = lineBottom;
                        float f7 = f3 + f6;
                        if (f7 <= oheVar.d0 + i3 || f7 >= oheVar.F.getMeasuredHeight()) {
                            i = i3;
                            rectF2.setEmpty();
                            z = z3;
                        } else if (isRtlCharAt2) {
                            i = i3;
                            canvas.save();
                            float f8 = M;
                            canvas.translate(f5 - f8, f6);
                            float interpolation = overshootInterpolator.getInterpolation(oheVar.V);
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
                            rectF2.inset(-nm.M(8.0f), -nm.M(8.0f));
                            z = z3;
                        } else {
                            canvas.save();
                            canvas.translate(f5, f6);
                            float interpolation2 = overshootInterpolator.getInterpolation(oheVar.V);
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
                            rectF2.inset(-nm.M(8.0f), -nm.M(8.0f));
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
                ghbVar = ghbVar2;
                i = i3;
                z = false;
                i2 = z ? 1 : 0;
                z2 = z;
                canvas.restore();
                r19 = z2;
            } else {
                ghbVar = ghbVar2;
                i = i3;
                c = 1;
                r19 = 0;
                f = 2.0f;
                f2 = 8.0f;
                i2 = 0;
            }
            oheVar.N();
            if (oheVar.W != null) {
                canvas.save();
                int[] k2 = oheVar.k();
                float f14 = k2[c] + oheVar.b;
                float f15 = k2[r19] + oheVar.a;
                canvas.translate(f15, f14);
                boolean z4 = r19;
                int length3 = oheVar.r(oheVar.W, z4).length();
                int i6 = oheVar.u;
                if (i6 >= 0 && i6 <= length3) {
                    oheVar.h(i6, vk2Var, z4);
                    Layout layout2 = (Layout) vk2Var.d;
                    if (layout2 != null) {
                        int i7 = oheVar.u - vk2Var.a;
                        int lineForOffset2 = layout2.getLineForOffset(i7);
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(i7);
                        int lineBottom2 = (int) (layout2.getLineBottom(lineForOffset2) + vk2Var.b);
                        float f16 = primaryHorizontal2 + vk2Var.c;
                        Rect rect2 = (Rect) vk2Var.e;
                        if (rect2 != null) {
                            f16 = rect2.left - oheVar.a;
                            lineBottom2 = rect2.bottom - oheVar.b;
                            isRtlCharAt = false;
                        } else {
                            isRtlCharAt = layout2.isRtlCharAt(oheVar.u);
                        }
                        float f17 = lineBottom2;
                        float f18 = f14 + f17;
                        if (f18 <= i + oheVar.d0 || f18 >= oheVar.F.getMeasuredHeight()) {
                            if (f18 > 0.0f && f18 - oheVar.l() < oheVar.F.getMeasuredHeight()) {
                                i2++;
                            }
                            rectF.setEmpty();
                        } else if (isRtlCharAt) {
                            canvas.save();
                            canvas.translate(f16, f17);
                            float interpolation3 = overshootInterpolator.getInterpolation(oheVar.V);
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
                            rectF.inset(-nm.M(f2), -nm.M(f2));
                        } else {
                            canvas.save();
                            float f22 = M;
                            canvas.translate(f16 - f22, f17);
                            float interpolation4 = overshootInterpolator.getInterpolation(oheVar.V);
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
                            rectF.inset(-nm.M(f2), -nm.M(f2));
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
            if (i2 != 0 && oheVar.i) {
                if (!oheVar.j) {
                    oheVar.M();
                }
                oheVar.T(oheVar.b0);
                if (oheVar.I != oheVar.H || oheVar.L != oheVar.K) {
                    invalidate();
                }
            }
            if (!oheVar.Q) {
                nm.r(ghbVar);
                nm.h3(ghbVar);
            }
            tp4 tp4Var = oheVar.Y;
            if (tp4Var != null) {
                tp4Var.invalidateContentRect();
                tp4 tp4Var2 = oheVar.Y;
                if (tp4Var2 != null) {
                    tp4Var2.c();
                }
            }
            if (oheVar.k) {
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
        ohe oheVar = this.r;
        ghb ghbVar = oheVar.m0;
        zge zgeVar = oheVar.e0;
        vk2 vk2Var = oheVar.a0;
        boolean z2 = false;
        if (oheVar.w()) {
            if (motionEvent.getPointerCount() > 1) {
                return oheVar.i;
            }
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int i = oheVar.b0 - x;
            oheVar.b0 = x;
            int action = motionEvent.getAction();
            if (action == 0) {
                if (!oheVar.i) {
                    float f3 = x;
                    float f4 = y;
                    if (oheVar.S.contains(f3, f4)) {
                        oheVar.N();
                        if (oheVar.W != null) {
                            oheVar.i = true;
                            oheVar.j = true;
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A = oheVar.A(oheVar.u);
                            float l = oheVar.l() / 2;
                            int[] k = oheVar.k();
                            if (oheVar.h0) {
                                oheVar.f = ((A[0] + oheVar.a) + k[0]) - x;
                            } else {
                                oheVar.f = 0.0f;
                            }
                            oheVar.g = (((A[1] + oheVar.b) + k[1]) - y) - l;
                            oheVar.t();
                            oheVar.C.invalidate();
                            return true;
                        }
                    } else {
                        if (!oheVar.T.contains(f3, f4)) {
                            oheVar.i = false;
                            oheVar.e = true;
                            return oheVar.i;
                        }
                        oheVar.M();
                        if (oheVar.W != null) {
                            oheVar.i = true;
                            oheVar.j = false;
                            ViewParent parent3 = getParent();
                            if (parent3 != null) {
                                parent3.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A2 = oheVar.A(oheVar.v);
                            float l2 = oheVar.l() / 2;
                            int[] k2 = oheVar.k();
                            oheVar.f = ((A2[0] + oheVar.a) + k2[0]) - x;
                            oheVar.g = (((A2[1] + oheVar.b) + k2[1]) - y) - l2;
                            oheVar.T(oheVar.b0);
                            oheVar.t();
                            oheVar.C.invalidate();
                            return true;
                        }
                    }
                }
                return true;
            }
            if (action != 1) {
                if (action == 2) {
                    if (oheVar.i) {
                        if (oheVar.j) {
                            oheVar.N();
                        } else {
                            oheVar.M();
                        }
                        if (oheVar.W == null) {
                            return oheVar.i;
                        }
                        int i2 = (int) (x + oheVar.f);
                        int i3 = (int) (y + oheVar.g);
                        boolean O = oheVar.O(i2, i3);
                        if (oheVar.W != null) {
                            if (oheVar.j) {
                                oheVar.h(oheVar.u, vk2Var, false);
                            } else {
                                oheVar.h(oheVar.v, vk2Var, false);
                            }
                            if (((Layout) vk2Var.d) != null) {
                                float f5 = vk2Var.b;
                                jhe jheVar = oheVar.W;
                                int[] k3 = oheVar.k();
                                int i4 = i3 - k3[1];
                                int i5 = i2 - k3[0];
                                boolean z3 = oheVar.E != null;
                                boolean z4 = z3 && y - oheVar.m > oheVar.F.getMeasuredHeight() - oheVar.n() && (oheVar.j0 || oheVar.Z || oheVar.W.getBottom() > oheVar.F.getMeasuredHeight() - oheVar.n());
                                if (z3) {
                                    if (y < oheVar.o() + ((View) oheVar.F.getParent()).getTop() && (oheVar.Z || oheVar.W.getTop() < oheVar.o())) {
                                        z = true;
                                        if (!z4 || z) {
                                            if (!oheVar.N) {
                                                oheVar.N = true;
                                                nm.h3(zgeVar);
                                            }
                                            oheVar.O = z4;
                                            if (z4) {
                                                f = -oheVar.W.getTop();
                                                f2 = oheVar.g;
                                            } else {
                                                f = oheVar.F.getMeasuredHeight() - oheVar.W.getTop();
                                                f2 = oheVar.g;
                                            }
                                            i4 = (int) (f + f2);
                                        } else if (oheVar.N) {
                                            oheVar.N = false;
                                            nm.r(zgeVar);
                                        }
                                        j = oheVar.j(i5, i4, oheVar.a, oheVar.b, oheVar.W, false);
                                        if (j >= 0) {
                                            if (oheVar.R) {
                                                if (!O) {
                                                    if (j < oheVar.u) {
                                                        oheVar.R = false;
                                                        oheVar.j = true;
                                                        oheVar.t();
                                                    } else if (j > oheVar.v) {
                                                        oheVar.R = false;
                                                        oheVar.j = false;
                                                        oheVar.t();
                                                    }
                                                }
                                            }
                                            if (oheVar.j) {
                                                if (oheVar.u != j && oheVar.b(j)) {
                                                    CharSequence r = oheVar.r(oheVar.W, false);
                                                    oheVar.h(j, vk2Var, false);
                                                    Layout layout = (Layout) vk2Var.d;
                                                    oheVar.h(oheVar.u, vk2Var, false);
                                                    Layout layout2 = (Layout) vk2Var.d;
                                                    if (layout != null && layout2 != null) {
                                                        int i6 = j;
                                                        while (true) {
                                                            int i7 = i6 - 1;
                                                            if (i7 < 0 || !ohe.x(r.charAt(i7))) {
                                                                break;
                                                            }
                                                            i6--;
                                                        }
                                                        int lineForOffset = layout2.getLineForOffset(i6);
                                                        int lineForOffset2 = layout2.getLineForOffset(oheVar.u);
                                                        int lineForOffset3 = layout2.getLineForOffset(j);
                                                        if (O || layout != layout2 || (lineForOffset3 != layout2.getLineForOffset(oheVar.u) && lineForOffset3 == lineForOffset)) {
                                                            oheVar.z(j, i6, O, oheVar.a0.b, f5, jheVar);
                                                            nm.c4(oheVar.C);
                                                            oheVar.v();
                                                        } else if (-1 == layout2.getParagraphDirection(layout2.getLineForOffset(j)) || layout2.isRtlCharAt(j) || lineForOffset != lineForOffset2 || lineForOffset3 != lineForOffset) {
                                                            oheVar.u = j;
                                                            int i8 = oheVar.v;
                                                            if (j > i8) {
                                                                oheVar.v = j;
                                                                oheVar.u = i8;
                                                                oheVar.j = false;
                                                            }
                                                            nm.c4(oheVar.C);
                                                            oheVar.v();
                                                        } else {
                                                            int i9 = j;
                                                            while (true) {
                                                                int i10 = i9 + 1;
                                                                if (i10 >= r.length() || !ohe.x(r.charAt(i10))) {
                                                                    break;
                                                                }
                                                                i9 = i10;
                                                            }
                                                            int abs = Math.abs(j - i6);
                                                            int abs2 = Math.abs(j - i9);
                                                            if (oheVar.y) {
                                                                oheVar.y = i >= 0;
                                                            }
                                                            int i11 = j - 1;
                                                            boolean z5 = i11 > 0 && ohe.x(r.charAt(i11));
                                                            if (j >= r.length()) {
                                                                j = r.length();
                                                                charAt = '\n';
                                                            } else {
                                                                charAt = r.charAt(j);
                                                            }
                                                            if (oheVar.u >= r.length()) {
                                                                oheVar.u = r.length();
                                                                charAt2 = '\n';
                                                            } else {
                                                                charAt2 = r.charAt(oheVar.u);
                                                            }
                                                            int i12 = oheVar.u;
                                                            if ((j < i12 && abs < abs2) || ((j > i12 && i < 0) || !ohe.x(charAt) || ((ohe.x(charAt2) && !oheVar.y) || j == 0 || !z5 || charAt2 == '\n'))) {
                                                                if (!oheVar.y || j != 1) {
                                                                    if (j >= oheVar.u || !ohe.x(charAt) || ((ohe.x(charAt2) && !oheVar.y) || charAt2 == '\n')) {
                                                                        oheVar.u = j;
                                                                        i6 = j;
                                                                    } else {
                                                                        oheVar.u = i6;
                                                                        oheVar.y = true;
                                                                    }
                                                                    int i13 = oheVar.v;
                                                                    if (i6 > i13) {
                                                                        oheVar.v = i6;
                                                                        oheVar.u = i13;
                                                                        oheVar.j = false;
                                                                    }
                                                                    nm.c4(oheVar.C);
                                                                    oheVar.v();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                oheVar.E();
                                            } else {
                                                if (j != oheVar.v && oheVar.b(j)) {
                                                    CharSequence r2 = oheVar.r(oheVar.W, false);
                                                    int i14 = j;
                                                    while (i14 < r2.length() && ohe.x(r2.charAt(i14))) {
                                                        i14++;
                                                    }
                                                    oheVar.h(j, vk2Var, false);
                                                    Layout layout3 = (Layout) vk2Var.d;
                                                    oheVar.h(oheVar.v, vk2Var, false);
                                                    Layout layout4 = (Layout) vk2Var.d;
                                                    if (layout3 != null && layout4 != null) {
                                                        if (j > r2.length()) {
                                                            j = r2.length();
                                                        }
                                                        int lineForOffset4 = layout4.getLineForOffset(i14);
                                                        int lineForOffset5 = layout4.getLineForOffset(oheVar.v);
                                                        int lineForOffset6 = layout4.getLineForOffset(j);
                                                        if (O || layout3 != layout4 || (lineForOffset6 != layout4.getLineForOffset(oheVar.v) && lineForOffset6 == lineForOffset4)) {
                                                            oheVar.z(j, i14, O, oheVar.a0.b, f5, jheVar);
                                                            nm.c4(oheVar.C);
                                                            oheVar.v();
                                                        } else if (-1 == layout4.getParagraphDirection(layout4.getLineForOffset(j)) || layout4.isRtlCharAt(j) || lineForOffset5 != lineForOffset4 || lineForOffset6 != lineForOffset4) {
                                                            oheVar.v = j;
                                                            int i15 = oheVar.u;
                                                            if (i15 > j) {
                                                                oheVar.v = i15;
                                                                oheVar.u = j;
                                                                oheVar.j = true;
                                                            }
                                                            nm.c4(oheVar.C);
                                                            oheVar.v();
                                                        } else {
                                                            int i16 = j;
                                                            while (true) {
                                                                int i17 = i16 - 1;
                                                                if (i17 < 0 || !ohe.x(r2.charAt(i17))) {
                                                                    break;
                                                                }
                                                                i16--;
                                                            }
                                                            int abs3 = Math.abs(j - i14);
                                                            int abs4 = Math.abs(j - i16);
                                                            int i18 = j - 1;
                                                            boolean z6 = i18 > 0 && ohe.x(r2.charAt(i18));
                                                            if (oheVar.y) {
                                                                oheVar.y = i <= 0;
                                                            }
                                                            int i19 = oheVar.v;
                                                            if (i19 > 0 && ohe.x(r2.charAt(i19 - 1))) {
                                                                z2 = true;
                                                            }
                                                            int i20 = oheVar.v;
                                                            if ((j > i20 && abs3 <= abs4) || ((j < i20 && i > 0) || !z6 || (z2 && !oheVar.y))) {
                                                                if (j <= i20 || !z6 || (z2 && !oheVar.y)) {
                                                                    oheVar.v = j;
                                                                    i14 = j;
                                                                } else {
                                                                    oheVar.v = i14;
                                                                    oheVar.y = true;
                                                                }
                                                                int i21 = oheVar.u;
                                                                if (i21 > i14) {
                                                                    oheVar.v = i21;
                                                                    oheVar.u = i14;
                                                                    oheVar.j = true;
                                                                }
                                                                nm.c4(oheVar.C);
                                                                oheVar.v();
                                                            }
                                                        }
                                                    }
                                                }
                                                oheVar.E();
                                            }
                                        }
                                        oheVar.T(oheVar.b0);
                                    }
                                }
                                z = false;
                                if (z4) {
                                }
                                if (!oheVar.N) {
                                }
                                oheVar.O = z4;
                                if (z4) {
                                }
                                i4 = (int) (f + f2);
                                j = oheVar.j(i5, i4, oheVar.a, oheVar.b, oheVar.W, false);
                                if (j >= 0) {
                                }
                                oheVar.T(oheVar.b0);
                            }
                        }
                        return true;
                    }
                }
                return oheVar.i;
            }
            oheVar.u();
            if (oheVar.i && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            oheVar.i = false;
            oheVar.R = false;
            oheVar.k = false;
            if (oheVar.w()) {
                oheVar.C.invalidate();
                nm.r(ghbVar);
                nm.h3(ghbVar);
                oheVar.S();
            }
            if (oheVar.N) {
                oheVar.N = false;
                nm.r(zgeVar);
            }
            return oheVar.i;
        }
        return false;
    }
}
