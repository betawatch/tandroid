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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ksb extends View {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    Path e;
    public final ArrayList f;
    public float h;
    public float n;
    public final /* synthetic */ lsb r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ksb(lsb lsbVar, Context context) {
        super(context);
        this.r = lsbVar;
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
        lsb lsbVar = this.r;
        if (lsbVar.w() && !lsbVar.i) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
                this.d = System.currentTimeMillis();
            } else if (action == 1 && System.currentTimeMillis() - this.d < 200 && yze.b((int) this.b, (int) this.c, (int) motionEvent.getX(), (int) motionEvent.getY()) < lsbVar.m) {
                lsbVar.J(motionEvent.getRawX(), motionEvent.getRawY());
                lsbVar.t();
                lsbVar.e(false);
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
        lsb lsbVar = this.r;
        if (!lsbVar.i0 || (viewGroup = lsbVar.F) == null) {
            return;
        }
        viewGroup.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [android.view.View, ksb] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ocb ocbVar;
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
        lsb lsbVar = this.r;
        ocb ocbVar2 = lsbVar.m0;
        OvershootInterpolator overshootInterpolator = lsbVar.c0;
        RectF rectF = lsbVar.S;
        RectF rectF2 = lsbVar.T;
        sk2 sk2Var = lsbVar.a0;
        if (lsbVar.w()) {
            int M = ol.M(22.0f);
            int i3 = lsbVar.x;
            lsbVar.M();
            gsb gsbVar = lsbVar.W;
            Paint paint = this.a;
            if (gsbVar != null) {
                canvas.save();
                int[] k = lsbVar.k();
                f = 2.0f;
                float f3 = k[1] + lsbVar.b;
                c = 1;
                float f4 = k[0] + lsbVar.a;
                canvas.translate(f4, f3);
                gsb gsbVar2 = lsbVar.W;
                f2 = 8.0f;
                t87 messageObject = gsbVar2 instanceof ld2 ? ((ld2) gsbVar2).getMessageObject() : null;
                if (messageObject == null || !messageObject.O3()) {
                    paint.setColor(lsbVar.s(xtb.mg));
                } else {
                    paint.setColor(lsbVar.s(xtb.Nc));
                }
                int length = lsbVar.r(lsbVar.W, false).length();
                int i4 = lsbVar.v;
                if (i4 >= 0 && i4 <= length) {
                    lsbVar.h(i4, sk2Var, false);
                    Layout layout = (Layout) sk2Var.d;
                    if (layout != null) {
                        boolean z3 = false;
                        int i5 = lsbVar.v - sk2Var.a;
                        int length2 = layout.getText().length();
                        if (i5 > length2) {
                            i5 = length2;
                        }
                        int lineForOffset = layout.getLineForOffset(i5);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i5);
                        ocbVar = ocbVar2;
                        int lineBottom = (int) (layout.getLineBottom(lineForOffset) + sk2Var.b);
                        float f5 = primaryHorizontal + sk2Var.c;
                        Rect rect = (Rect) sk2Var.e;
                        if (rect != null) {
                            f5 = rect.right - lsbVar.a;
                            lineBottom = rect.bottom - lsbVar.b;
                            isRtlCharAt2 = false;
                        } else {
                            isRtlCharAt2 = layout.isRtlCharAt(lsbVar.v);
                        }
                        float f6 = lineBottom;
                        float f7 = f3 + f6;
                        if (f7 <= lsbVar.d0 + i3 || f7 >= lsbVar.F.getMeasuredHeight()) {
                            i = i3;
                            rectF2.setEmpty();
                            z = z3;
                        } else if (isRtlCharAt2) {
                            i = i3;
                            canvas.save();
                            float f8 = M;
                            canvas.translate(f5 - f8, f6);
                            float interpolation = overshootInterpolator.getInterpolation(lsbVar.V);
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
                            float interpolation2 = overshootInterpolator.getInterpolation(lsbVar.V);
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
                ocbVar = ocbVar2;
                i = i3;
                z = false;
                i2 = z ? 1 : 0;
                z2 = z;
                canvas.restore();
                r19 = z2;
            } else {
                ocbVar = ocbVar2;
                i = i3;
                c = 1;
                r19 = 0;
                f = 2.0f;
                f2 = 8.0f;
                i2 = 0;
            }
            lsbVar.N();
            if (lsbVar.W != null) {
                canvas.save();
                int[] k2 = lsbVar.k();
                float f14 = k2[c] + lsbVar.b;
                float f15 = k2[r19] + lsbVar.a;
                canvas.translate(f15, f14);
                boolean z4 = r19;
                int length3 = lsbVar.r(lsbVar.W, z4).length();
                int i6 = lsbVar.u;
                if (i6 >= 0 && i6 <= length3) {
                    lsbVar.h(i6, sk2Var, z4);
                    Layout layout2 = (Layout) sk2Var.d;
                    if (layout2 != null) {
                        int i7 = lsbVar.u - sk2Var.a;
                        int lineForOffset2 = layout2.getLineForOffset(i7);
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(i7);
                        int lineBottom2 = (int) (layout2.getLineBottom(lineForOffset2) + sk2Var.b);
                        float f16 = primaryHorizontal2 + sk2Var.c;
                        Rect rect2 = (Rect) sk2Var.e;
                        if (rect2 != null) {
                            f16 = rect2.left - lsbVar.a;
                            lineBottom2 = rect2.bottom - lsbVar.b;
                            isRtlCharAt = false;
                        } else {
                            isRtlCharAt = layout2.isRtlCharAt(lsbVar.u);
                        }
                        float f17 = lineBottom2;
                        float f18 = f14 + f17;
                        if (f18 <= i + lsbVar.d0 || f18 >= lsbVar.F.getMeasuredHeight()) {
                            if (f18 > 0.0f && f18 - lsbVar.l() < lsbVar.F.getMeasuredHeight()) {
                                i2++;
                            }
                            rectF.setEmpty();
                        } else if (isRtlCharAt) {
                            canvas.save();
                            canvas.translate(f16, f17);
                            float interpolation3 = overshootInterpolator.getInterpolation(lsbVar.V);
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
                            float interpolation4 = overshootInterpolator.getInterpolation(lsbVar.V);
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
            if (i2 != 0 && lsbVar.i) {
                if (!lsbVar.j) {
                    lsbVar.M();
                }
                lsbVar.T(lsbVar.b0);
                if (lsbVar.I != lsbVar.H || lsbVar.L != lsbVar.K) {
                    invalidate();
                }
            }
            if (!lsbVar.Q) {
                ol.r(ocbVar);
                ol.d3(ocbVar);
            }
            un4 un4Var = lsbVar.Y;
            if (un4Var != null) {
                un4Var.invalidateContentRect();
                un4 un4Var2 = lsbVar.Y;
                if (un4Var2 != null) {
                    un4Var2.c();
                }
            }
            if (lsbVar.k) {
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
        lsb lsbVar = this.r;
        ocb ocbVar = lsbVar.m0;
        wrb wrbVar = lsbVar.e0;
        sk2 sk2Var = lsbVar.a0;
        boolean z2 = false;
        if (lsbVar.w()) {
            if (motionEvent.getPointerCount() > 1) {
                return lsbVar.i;
            }
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int i = lsbVar.b0 - x;
            lsbVar.b0 = x;
            int action = motionEvent.getAction();
            if (action == 0) {
                if (!lsbVar.i) {
                    float f3 = x;
                    float f4 = y;
                    if (lsbVar.S.contains(f3, f4)) {
                        lsbVar.N();
                        if (lsbVar.W != null) {
                            lsbVar.i = true;
                            lsbVar.j = true;
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A = lsbVar.A(lsbVar.u);
                            float l = lsbVar.l() / 2;
                            int[] k = lsbVar.k();
                            if (lsbVar.h0) {
                                lsbVar.f = ((A[0] + lsbVar.a) + k[0]) - x;
                            } else {
                                lsbVar.f = 0.0f;
                            }
                            lsbVar.g = (((A[1] + lsbVar.b) + k[1]) - y) - l;
                            lsbVar.t();
                            lsbVar.C.invalidate();
                            return true;
                        }
                    } else {
                        if (!lsbVar.T.contains(f3, f4)) {
                            lsbVar.i = false;
                            lsbVar.e = true;
                            return lsbVar.i;
                        }
                        lsbVar.M();
                        if (lsbVar.W != null) {
                            lsbVar.i = true;
                            lsbVar.j = false;
                            ViewParent parent3 = getParent();
                            if (parent3 != null) {
                                parent3.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A2 = lsbVar.A(lsbVar.v);
                            float l2 = lsbVar.l() / 2;
                            int[] k2 = lsbVar.k();
                            lsbVar.f = ((A2[0] + lsbVar.a) + k2[0]) - x;
                            lsbVar.g = (((A2[1] + lsbVar.b) + k2[1]) - y) - l2;
                            lsbVar.T(lsbVar.b0);
                            lsbVar.t();
                            lsbVar.C.invalidate();
                            return true;
                        }
                    }
                }
                return true;
            }
            if (action != 1) {
                if (action == 2) {
                    if (lsbVar.i) {
                        if (lsbVar.j) {
                            lsbVar.N();
                        } else {
                            lsbVar.M();
                        }
                        if (lsbVar.W == null) {
                            return lsbVar.i;
                        }
                        int i2 = (int) (x + lsbVar.f);
                        int i3 = (int) (y + lsbVar.g);
                        boolean O = lsbVar.O(i2, i3);
                        if (lsbVar.W != null) {
                            if (lsbVar.j) {
                                lsbVar.h(lsbVar.u, sk2Var, false);
                            } else {
                                lsbVar.h(lsbVar.v, sk2Var, false);
                            }
                            if (((Layout) sk2Var.d) != null) {
                                float f5 = sk2Var.b;
                                gsb gsbVar = lsbVar.W;
                                int[] k3 = lsbVar.k();
                                int i4 = i3 - k3[1];
                                int i5 = i2 - k3[0];
                                boolean z3 = lsbVar.E != null;
                                boolean z4 = z3 && y - lsbVar.m > lsbVar.F.getMeasuredHeight() - lsbVar.n() && (lsbVar.j0 || lsbVar.Z || lsbVar.W.getBottom() > lsbVar.F.getMeasuredHeight() - lsbVar.n());
                                if (z3) {
                                    if (y < lsbVar.o() + ((View) lsbVar.F.getParent()).getTop() && (lsbVar.Z || lsbVar.W.getTop() < lsbVar.o())) {
                                        z = true;
                                        if (!z4 || z) {
                                            if (!lsbVar.N) {
                                                lsbVar.N = true;
                                                ol.d3(wrbVar);
                                            }
                                            lsbVar.O = z4;
                                            if (z4) {
                                                f = -lsbVar.W.getTop();
                                                f2 = lsbVar.g;
                                            } else {
                                                f = lsbVar.F.getMeasuredHeight() - lsbVar.W.getTop();
                                                f2 = lsbVar.g;
                                            }
                                            i4 = (int) (f + f2);
                                        } else if (lsbVar.N) {
                                            lsbVar.N = false;
                                            ol.r(wrbVar);
                                        }
                                        j = lsbVar.j(i5, i4, lsbVar.a, lsbVar.b, lsbVar.W, false);
                                        if (j >= 0) {
                                            if (lsbVar.R) {
                                                if (!O) {
                                                    if (j < lsbVar.u) {
                                                        lsbVar.R = false;
                                                        lsbVar.j = true;
                                                        lsbVar.t();
                                                    } else if (j > lsbVar.v) {
                                                        lsbVar.R = false;
                                                        lsbVar.j = false;
                                                        lsbVar.t();
                                                    }
                                                }
                                            }
                                            if (lsbVar.j) {
                                                if (lsbVar.u != j && lsbVar.b(j)) {
                                                    CharSequence r = lsbVar.r(lsbVar.W, false);
                                                    lsbVar.h(j, sk2Var, false);
                                                    Layout layout = (Layout) sk2Var.d;
                                                    lsbVar.h(lsbVar.u, sk2Var, false);
                                                    Layout layout2 = (Layout) sk2Var.d;
                                                    if (layout != null && layout2 != null) {
                                                        int i6 = j;
                                                        while (true) {
                                                            int i7 = i6 - 1;
                                                            if (i7 < 0 || !lsb.x(r.charAt(i7))) {
                                                                break;
                                                            }
                                                            i6--;
                                                        }
                                                        int lineForOffset = layout2.getLineForOffset(i6);
                                                        int lineForOffset2 = layout2.getLineForOffset(lsbVar.u);
                                                        int lineForOffset3 = layout2.getLineForOffset(j);
                                                        if (O || layout != layout2 || (lineForOffset3 != layout2.getLineForOffset(lsbVar.u) && lineForOffset3 == lineForOffset)) {
                                                            lsbVar.z(j, i6, O, lsbVar.a0.b, f5, gsbVar);
                                                            ol.X3(lsbVar.C);
                                                            lsbVar.v();
                                                        } else if (-1 == layout2.getParagraphDirection(layout2.getLineForOffset(j)) || layout2.isRtlCharAt(j) || lineForOffset != lineForOffset2 || lineForOffset3 != lineForOffset) {
                                                            lsbVar.u = j;
                                                            int i8 = lsbVar.v;
                                                            if (j > i8) {
                                                                lsbVar.v = j;
                                                                lsbVar.u = i8;
                                                                lsbVar.j = false;
                                                            }
                                                            ol.X3(lsbVar.C);
                                                            lsbVar.v();
                                                        } else {
                                                            int i9 = j;
                                                            while (true) {
                                                                int i10 = i9 + 1;
                                                                if (i10 >= r.length() || !lsb.x(r.charAt(i10))) {
                                                                    break;
                                                                }
                                                                i9 = i10;
                                                            }
                                                            int abs = Math.abs(j - i6);
                                                            int abs2 = Math.abs(j - i9);
                                                            if (lsbVar.y) {
                                                                lsbVar.y = i >= 0;
                                                            }
                                                            int i11 = j - 1;
                                                            boolean z5 = i11 > 0 && lsb.x(r.charAt(i11));
                                                            if (j >= r.length()) {
                                                                j = r.length();
                                                                charAt = '\n';
                                                            } else {
                                                                charAt = r.charAt(j);
                                                            }
                                                            if (lsbVar.u >= r.length()) {
                                                                lsbVar.u = r.length();
                                                                charAt2 = '\n';
                                                            } else {
                                                                charAt2 = r.charAt(lsbVar.u);
                                                            }
                                                            int i12 = lsbVar.u;
                                                            if ((j < i12 && abs < abs2) || ((j > i12 && i < 0) || !lsb.x(charAt) || ((lsb.x(charAt2) && !lsbVar.y) || j == 0 || !z5 || charAt2 == '\n'))) {
                                                                if (!lsbVar.y || j != 1) {
                                                                    if (j >= lsbVar.u || !lsb.x(charAt) || ((lsb.x(charAt2) && !lsbVar.y) || charAt2 == '\n')) {
                                                                        lsbVar.u = j;
                                                                        i6 = j;
                                                                    } else {
                                                                        lsbVar.u = i6;
                                                                        lsbVar.y = true;
                                                                    }
                                                                    int i13 = lsbVar.v;
                                                                    if (i6 > i13) {
                                                                        lsbVar.v = i6;
                                                                        lsbVar.u = i13;
                                                                        lsbVar.j = false;
                                                                    }
                                                                    ol.X3(lsbVar.C);
                                                                    lsbVar.v();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                lsbVar.E();
                                            } else {
                                                if (j != lsbVar.v && lsbVar.b(j)) {
                                                    CharSequence r2 = lsbVar.r(lsbVar.W, false);
                                                    int i14 = j;
                                                    while (i14 < r2.length() && lsb.x(r2.charAt(i14))) {
                                                        i14++;
                                                    }
                                                    lsbVar.h(j, sk2Var, false);
                                                    Layout layout3 = (Layout) sk2Var.d;
                                                    lsbVar.h(lsbVar.v, sk2Var, false);
                                                    Layout layout4 = (Layout) sk2Var.d;
                                                    if (layout3 != null && layout4 != null) {
                                                        if (j > r2.length()) {
                                                            j = r2.length();
                                                        }
                                                        int lineForOffset4 = layout4.getLineForOffset(i14);
                                                        int lineForOffset5 = layout4.getLineForOffset(lsbVar.v);
                                                        int lineForOffset6 = layout4.getLineForOffset(j);
                                                        if (O || layout3 != layout4 || (lineForOffset6 != layout4.getLineForOffset(lsbVar.v) && lineForOffset6 == lineForOffset4)) {
                                                            lsbVar.z(j, i14, O, lsbVar.a0.b, f5, gsbVar);
                                                            ol.X3(lsbVar.C);
                                                            lsbVar.v();
                                                        } else if (-1 == layout4.getParagraphDirection(layout4.getLineForOffset(j)) || layout4.isRtlCharAt(j) || lineForOffset5 != lineForOffset4 || lineForOffset6 != lineForOffset4) {
                                                            lsbVar.v = j;
                                                            int i15 = lsbVar.u;
                                                            if (i15 > j) {
                                                                lsbVar.v = i15;
                                                                lsbVar.u = j;
                                                                lsbVar.j = true;
                                                            }
                                                            ol.X3(lsbVar.C);
                                                            lsbVar.v();
                                                        } else {
                                                            int i16 = j;
                                                            while (true) {
                                                                int i17 = i16 - 1;
                                                                if (i17 < 0 || !lsb.x(r2.charAt(i17))) {
                                                                    break;
                                                                }
                                                                i16--;
                                                            }
                                                            int abs3 = Math.abs(j - i14);
                                                            int abs4 = Math.abs(j - i16);
                                                            int i18 = j - 1;
                                                            boolean z6 = i18 > 0 && lsb.x(r2.charAt(i18));
                                                            if (lsbVar.y) {
                                                                lsbVar.y = i <= 0;
                                                            }
                                                            int i19 = lsbVar.v;
                                                            if (i19 > 0 && lsb.x(r2.charAt(i19 - 1))) {
                                                                z2 = true;
                                                            }
                                                            int i20 = lsbVar.v;
                                                            if ((j > i20 && abs3 <= abs4) || ((j < i20 && i > 0) || !z6 || (z2 && !lsbVar.y))) {
                                                                if (j <= i20 || !z6 || (z2 && !lsbVar.y)) {
                                                                    lsbVar.v = j;
                                                                    i14 = j;
                                                                } else {
                                                                    lsbVar.v = i14;
                                                                    lsbVar.y = true;
                                                                }
                                                                int i21 = lsbVar.u;
                                                                if (i21 > i14) {
                                                                    lsbVar.v = i21;
                                                                    lsbVar.u = i14;
                                                                    lsbVar.j = true;
                                                                }
                                                                ol.X3(lsbVar.C);
                                                                lsbVar.v();
                                                            }
                                                        }
                                                    }
                                                }
                                                lsbVar.E();
                                            }
                                        }
                                        lsbVar.T(lsbVar.b0);
                                    }
                                }
                                z = false;
                                if (z4) {
                                }
                                if (!lsbVar.N) {
                                }
                                lsbVar.O = z4;
                                if (z4) {
                                }
                                i4 = (int) (f + f2);
                                j = lsbVar.j(i5, i4, lsbVar.a, lsbVar.b, lsbVar.W, false);
                                if (j >= 0) {
                                }
                                lsbVar.T(lsbVar.b0);
                            }
                        }
                        return true;
                    }
                }
                return lsbVar.i;
            }
            lsbVar.u();
            if (lsbVar.i && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            lsbVar.i = false;
            lsbVar.R = false;
            lsbVar.k = false;
            if (lsbVar.w()) {
                lsbVar.C.invalidate();
                ol.r(ocbVar);
                ol.d3(ocbVar);
                lsbVar.S();
            }
            if (lsbVar.N) {
                lsbVar.N = false;
                ol.r(wrbVar);
            }
            return lsbVar.i;
        }
        return false;
    }
}
