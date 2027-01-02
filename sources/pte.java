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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pte extends View {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    Path e;
    public final ArrayList f;
    public float h;
    public float n;
    public final /* synthetic */ qte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pte(qte qteVar, Context context) {
        super(context);
        this.r = qteVar;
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
        qte qteVar = this.r;
        if (qteVar.w() && !qteVar.i) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
                this.d = System.currentTimeMillis();
            } else if (action == 1 && System.currentTimeMillis() - this.d < 200 && o3i.b((int) this.b, (int) this.c, (int) motionEvent.getX(), (int) motionEvent.getY()) < qteVar.m) {
                qteVar.J(motionEvent.getRawX(), motionEvent.getRawY());
                qteVar.t();
                qteVar.e(false);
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
        qte qteVar = this.r;
        if (!qteVar.i0 || (viewGroup = qteVar.F) == null) {
            return;
        }
        viewGroup.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [android.view.View, pte] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        x7b x7bVar;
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
        qte qteVar = this.r;
        x7b x7bVar2 = qteVar.m0;
        OvershootInterpolator overshootInterpolator = qteVar.c0;
        RectF rectF = qteVar.S;
        RectF rectF2 = qteVar.T;
        oi2 oi2Var = qteVar.a0;
        if (qteVar.w()) {
            int M = pm.M(22.0f);
            int i3 = qteVar.x;
            qteVar.M();
            lte lteVar = qteVar.W;
            Paint paint = this.a;
            if (lteVar != null) {
                canvas.save();
                int[] k = qteVar.k();
                f = 2.0f;
                float f3 = k[1] + qteVar.b;
                c = 1;
                float f4 = k[0] + qteVar.a;
                canvas.translate(f4, f3);
                lte lteVar2 = qteVar.W;
                f2 = 8.0f;
                n57 messageObject = lteVar2 instanceof nb2 ? ((nb2) lteVar2).getMessageObject() : null;
                if (messageObject == null || !messageObject.c4()) {
                    paint.setColor(qteVar.s(eve.gg));
                } else {
                    paint.setColor(qteVar.s(eve.Hc));
                }
                int length = qteVar.r(qteVar.W, false).length();
                int i4 = qteVar.v;
                if (i4 >= 0 && i4 <= length) {
                    qteVar.h(i4, oi2Var, false);
                    Layout layout = (Layout) oi2Var.d;
                    if (layout != null) {
                        boolean z3 = false;
                        int i5 = qteVar.v - oi2Var.a;
                        int length2 = layout.getText().length();
                        if (i5 > length2) {
                            i5 = length2;
                        }
                        int lineForOffset = layout.getLineForOffset(i5);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i5);
                        x7bVar = x7bVar2;
                        int lineBottom = (int) (layout.getLineBottom(lineForOffset) + oi2Var.b);
                        float f5 = primaryHorizontal + oi2Var.c;
                        Rect rect = (Rect) oi2Var.e;
                        if (rect != null) {
                            f5 = rect.right - qteVar.a;
                            lineBottom = rect.bottom - qteVar.b;
                            isRtlCharAt2 = false;
                        } else {
                            isRtlCharAt2 = layout.isRtlCharAt(qteVar.v);
                        }
                        float f6 = lineBottom;
                        float f7 = f3 + f6;
                        if (f7 <= qteVar.d0 + i3 || f7 >= qteVar.F.getMeasuredHeight()) {
                            i = i3;
                            rectF2.setEmpty();
                            z = z3;
                        } else if (isRtlCharAt2) {
                            i = i3;
                            canvas.save();
                            float f8 = M;
                            canvas.translate(f5 - f8, f6);
                            float interpolation = overshootInterpolator.getInterpolation(qteVar.V);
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
                            rectF2.inset(-pm.M(8.0f), -pm.M(8.0f));
                            z = z3;
                        } else {
                            canvas.save();
                            canvas.translate(f5, f6);
                            float interpolation2 = overshootInterpolator.getInterpolation(qteVar.V);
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
                            rectF2.inset(-pm.M(8.0f), -pm.M(8.0f));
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
                x7bVar = x7bVar2;
                i = i3;
                z = false;
                i2 = z ? 1 : 0;
                z2 = z;
                canvas.restore();
                r19 = z2;
            } else {
                x7bVar = x7bVar2;
                i = i3;
                c = 1;
                r19 = 0;
                f = 2.0f;
                f2 = 8.0f;
                i2 = 0;
            }
            qteVar.N();
            if (qteVar.W != null) {
                canvas.save();
                int[] k2 = qteVar.k();
                float f14 = k2[c] + qteVar.b;
                float f15 = k2[r19] + qteVar.a;
                canvas.translate(f15, f14);
                boolean z4 = r19;
                int length3 = qteVar.r(qteVar.W, z4).length();
                int i6 = qteVar.u;
                if (i6 >= 0 && i6 <= length3) {
                    qteVar.h(i6, oi2Var, z4);
                    Layout layout2 = (Layout) oi2Var.d;
                    if (layout2 != null) {
                        int i7 = qteVar.u - oi2Var.a;
                        int lineForOffset2 = layout2.getLineForOffset(i7);
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(i7);
                        int lineBottom2 = (int) (layout2.getLineBottom(lineForOffset2) + oi2Var.b);
                        float f16 = primaryHorizontal2 + oi2Var.c;
                        Rect rect2 = (Rect) oi2Var.e;
                        if (rect2 != null) {
                            f16 = rect2.left - qteVar.a;
                            lineBottom2 = rect2.bottom - qteVar.b;
                            isRtlCharAt = false;
                        } else {
                            isRtlCharAt = layout2.isRtlCharAt(qteVar.u);
                        }
                        float f17 = lineBottom2;
                        float f18 = f14 + f17;
                        if (f18 <= i + qteVar.d0 || f18 >= qteVar.F.getMeasuredHeight()) {
                            if (f18 > 0.0f && f18 - qteVar.l() < qteVar.F.getMeasuredHeight()) {
                                i2++;
                            }
                            rectF.setEmpty();
                        } else if (isRtlCharAt) {
                            canvas.save();
                            canvas.translate(f16, f17);
                            float interpolation3 = overshootInterpolator.getInterpolation(qteVar.V);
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
                            rectF.inset(-pm.M(f2), -pm.M(f2));
                        } else {
                            canvas.save();
                            float f22 = M;
                            canvas.translate(f16 - f22, f17);
                            float interpolation4 = overshootInterpolator.getInterpolation(qteVar.V);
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
                            rectF.inset(-pm.M(f2), -pm.M(f2));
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
            if (i2 != 0 && qteVar.i) {
                if (!qteVar.j) {
                    qteVar.M();
                }
                qteVar.T(qteVar.b0);
                if (qteVar.I != qteVar.H || qteVar.L != qteVar.K) {
                    invalidate();
                }
            }
            if (!qteVar.Q) {
                pm.r(x7bVar);
                pm.h3(x7bVar);
            }
            ol4 ol4Var = qteVar.Y;
            if (ol4Var != null) {
                ol4Var.invalidateContentRect();
                ol4 ol4Var2 = qteVar.Y;
                if (ol4Var2 != null) {
                    ol4Var2.c();
                }
            }
            if (qteVar.k) {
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
        qte qteVar = this.r;
        x7b x7bVar = qteVar.m0;
        cte cteVar = qteVar.e0;
        oi2 oi2Var = qteVar.a0;
        boolean z2 = false;
        if (qteVar.w()) {
            if (motionEvent.getPointerCount() > 1) {
                return qteVar.i;
            }
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int i = qteVar.b0 - x;
            qteVar.b0 = x;
            int action = motionEvent.getAction();
            if (action == 0) {
                if (!qteVar.i) {
                    float f3 = x;
                    float f4 = y;
                    if (qteVar.S.contains(f3, f4)) {
                        qteVar.N();
                        if (qteVar.W != null) {
                            qteVar.i = true;
                            qteVar.j = true;
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A = qteVar.A(qteVar.u);
                            float l = qteVar.l() / 2;
                            int[] k = qteVar.k();
                            if (qteVar.h0) {
                                qteVar.f = ((A[0] + qteVar.a) + k[0]) - x;
                            } else {
                                qteVar.f = 0.0f;
                            }
                            qteVar.g = (((A[1] + qteVar.b) + k[1]) - y) - l;
                            qteVar.t();
                            qteVar.C.invalidate();
                            return true;
                        }
                    } else {
                        if (!qteVar.T.contains(f3, f4)) {
                            qteVar.i = false;
                            qteVar.e = true;
                            return qteVar.i;
                        }
                        qteVar.M();
                        if (qteVar.W != null) {
                            qteVar.i = true;
                            qteVar.j = false;
                            ViewParent parent3 = getParent();
                            if (parent3 != null) {
                                parent3.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A2 = qteVar.A(qteVar.v);
                            float l2 = qteVar.l() / 2;
                            int[] k2 = qteVar.k();
                            qteVar.f = ((A2[0] + qteVar.a) + k2[0]) - x;
                            qteVar.g = (((A2[1] + qteVar.b) + k2[1]) - y) - l2;
                            qteVar.T(qteVar.b0);
                            qteVar.t();
                            qteVar.C.invalidate();
                            return true;
                        }
                    }
                }
                return true;
            }
            if (action != 1) {
                if (action == 2) {
                    if (qteVar.i) {
                        if (qteVar.j) {
                            qteVar.N();
                        } else {
                            qteVar.M();
                        }
                        if (qteVar.W == null) {
                            return qteVar.i;
                        }
                        int i2 = (int) (x + qteVar.f);
                        int i3 = (int) (y + qteVar.g);
                        boolean O = qteVar.O(i2, i3);
                        if (qteVar.W != null) {
                            if (qteVar.j) {
                                qteVar.h(qteVar.u, oi2Var, false);
                            } else {
                                qteVar.h(qteVar.v, oi2Var, false);
                            }
                            if (((Layout) oi2Var.d) != null) {
                                float f5 = oi2Var.b;
                                lte lteVar = qteVar.W;
                                int[] k3 = qteVar.k();
                                int i4 = i3 - k3[1];
                                int i5 = i2 - k3[0];
                                boolean z3 = qteVar.E != null;
                                boolean z4 = z3 && y - qteVar.m > qteVar.F.getMeasuredHeight() - qteVar.n() && (qteVar.j0 || qteVar.Z || qteVar.W.getBottom() > qteVar.F.getMeasuredHeight() - qteVar.n());
                                if (z3) {
                                    if (y < qteVar.o() + ((View) qteVar.F.getParent()).getTop() && (qteVar.Z || qteVar.W.getTop() < qteVar.o())) {
                                        z = true;
                                        if (!z4 || z) {
                                            if (!qteVar.N) {
                                                qteVar.N = true;
                                                pm.h3(cteVar);
                                            }
                                            qteVar.O = z4;
                                            if (z4) {
                                                f = -qteVar.W.getTop();
                                                f2 = qteVar.g;
                                            } else {
                                                f = qteVar.F.getMeasuredHeight() - qteVar.W.getTop();
                                                f2 = qteVar.g;
                                            }
                                            i4 = (int) (f + f2);
                                        } else if (qteVar.N) {
                                            qteVar.N = false;
                                            pm.r(cteVar);
                                        }
                                        j = qteVar.j(i5, i4, qteVar.a, qteVar.b, qteVar.W, false);
                                        if (j >= 0) {
                                            if (qteVar.R) {
                                                if (!O) {
                                                    if (j < qteVar.u) {
                                                        qteVar.R = false;
                                                        qteVar.j = true;
                                                        qteVar.t();
                                                    } else if (j > qteVar.v) {
                                                        qteVar.R = false;
                                                        qteVar.j = false;
                                                        qteVar.t();
                                                    }
                                                }
                                            }
                                            if (qteVar.j) {
                                                if (qteVar.u != j && qteVar.b(j)) {
                                                    CharSequence r = qteVar.r(qteVar.W, false);
                                                    qteVar.h(j, oi2Var, false);
                                                    Layout layout = (Layout) oi2Var.d;
                                                    qteVar.h(qteVar.u, oi2Var, false);
                                                    Layout layout2 = (Layout) oi2Var.d;
                                                    if (layout != null && layout2 != null) {
                                                        int i6 = j;
                                                        while (true) {
                                                            int i7 = i6 - 1;
                                                            if (i7 < 0 || !qte.x(r.charAt(i7))) {
                                                                break;
                                                            }
                                                            i6--;
                                                        }
                                                        int lineForOffset = layout2.getLineForOffset(i6);
                                                        int lineForOffset2 = layout2.getLineForOffset(qteVar.u);
                                                        int lineForOffset3 = layout2.getLineForOffset(j);
                                                        if (O || layout != layout2 || (lineForOffset3 != layout2.getLineForOffset(qteVar.u) && lineForOffset3 == lineForOffset)) {
                                                            qteVar.z(j, i6, O, qteVar.a0.b, f5, lteVar);
                                                            pm.c4(qteVar.C);
                                                            qteVar.v();
                                                        } else if (-1 == layout2.getParagraphDirection(layout2.getLineForOffset(j)) || layout2.isRtlCharAt(j) || lineForOffset != lineForOffset2 || lineForOffset3 != lineForOffset) {
                                                            qteVar.u = j;
                                                            int i8 = qteVar.v;
                                                            if (j > i8) {
                                                                qteVar.v = j;
                                                                qteVar.u = i8;
                                                                qteVar.j = false;
                                                            }
                                                            pm.c4(qteVar.C);
                                                            qteVar.v();
                                                        } else {
                                                            int i9 = j;
                                                            while (true) {
                                                                int i10 = i9 + 1;
                                                                if (i10 >= r.length() || !qte.x(r.charAt(i10))) {
                                                                    break;
                                                                }
                                                                i9 = i10;
                                                            }
                                                            int abs = Math.abs(j - i6);
                                                            int abs2 = Math.abs(j - i9);
                                                            if (qteVar.y) {
                                                                qteVar.y = i >= 0;
                                                            }
                                                            int i11 = j - 1;
                                                            boolean z5 = i11 > 0 && qte.x(r.charAt(i11));
                                                            if (j >= r.length()) {
                                                                j = r.length();
                                                                charAt = '\n';
                                                            } else {
                                                                charAt = r.charAt(j);
                                                            }
                                                            if (qteVar.u >= r.length()) {
                                                                qteVar.u = r.length();
                                                                charAt2 = '\n';
                                                            } else {
                                                                charAt2 = r.charAt(qteVar.u);
                                                            }
                                                            int i12 = qteVar.u;
                                                            if ((j < i12 && abs < abs2) || ((j > i12 && i < 0) || !qte.x(charAt) || ((qte.x(charAt2) && !qteVar.y) || j == 0 || !z5 || charAt2 == '\n'))) {
                                                                if (!qteVar.y || j != 1) {
                                                                    if (j >= qteVar.u || !qte.x(charAt) || ((qte.x(charAt2) && !qteVar.y) || charAt2 == '\n')) {
                                                                        qteVar.u = j;
                                                                        i6 = j;
                                                                    } else {
                                                                        qteVar.u = i6;
                                                                        qteVar.y = true;
                                                                    }
                                                                    int i13 = qteVar.v;
                                                                    if (i6 > i13) {
                                                                        qteVar.v = i6;
                                                                        qteVar.u = i13;
                                                                        qteVar.j = false;
                                                                    }
                                                                    pm.c4(qteVar.C);
                                                                    qteVar.v();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                qteVar.E();
                                            } else {
                                                if (j != qteVar.v && qteVar.b(j)) {
                                                    CharSequence r2 = qteVar.r(qteVar.W, false);
                                                    int i14 = j;
                                                    while (i14 < r2.length() && qte.x(r2.charAt(i14))) {
                                                        i14++;
                                                    }
                                                    qteVar.h(j, oi2Var, false);
                                                    Layout layout3 = (Layout) oi2Var.d;
                                                    qteVar.h(qteVar.v, oi2Var, false);
                                                    Layout layout4 = (Layout) oi2Var.d;
                                                    if (layout3 != null && layout4 != null) {
                                                        if (j > r2.length()) {
                                                            j = r2.length();
                                                        }
                                                        int lineForOffset4 = layout4.getLineForOffset(i14);
                                                        int lineForOffset5 = layout4.getLineForOffset(qteVar.v);
                                                        int lineForOffset6 = layout4.getLineForOffset(j);
                                                        if (O || layout3 != layout4 || (lineForOffset6 != layout4.getLineForOffset(qteVar.v) && lineForOffset6 == lineForOffset4)) {
                                                            qteVar.z(j, i14, O, qteVar.a0.b, f5, lteVar);
                                                            pm.c4(qteVar.C);
                                                            qteVar.v();
                                                        } else if (-1 == layout4.getParagraphDirection(layout4.getLineForOffset(j)) || layout4.isRtlCharAt(j) || lineForOffset5 != lineForOffset4 || lineForOffset6 != lineForOffset4) {
                                                            qteVar.v = j;
                                                            int i15 = qteVar.u;
                                                            if (i15 > j) {
                                                                qteVar.v = i15;
                                                                qteVar.u = j;
                                                                qteVar.j = true;
                                                            }
                                                            pm.c4(qteVar.C);
                                                            qteVar.v();
                                                        } else {
                                                            int i16 = j;
                                                            while (true) {
                                                                int i17 = i16 - 1;
                                                                if (i17 < 0 || !qte.x(r2.charAt(i17))) {
                                                                    break;
                                                                }
                                                                i16--;
                                                            }
                                                            int abs3 = Math.abs(j - i14);
                                                            int abs4 = Math.abs(j - i16);
                                                            int i18 = j - 1;
                                                            boolean z6 = i18 > 0 && qte.x(r2.charAt(i18));
                                                            if (qteVar.y) {
                                                                qteVar.y = i <= 0;
                                                            }
                                                            int i19 = qteVar.v;
                                                            if (i19 > 0 && qte.x(r2.charAt(i19 - 1))) {
                                                                z2 = true;
                                                            }
                                                            int i20 = qteVar.v;
                                                            if ((j > i20 && abs3 <= abs4) || ((j < i20 && i > 0) || !z6 || (z2 && !qteVar.y))) {
                                                                if (j <= i20 || !z6 || (z2 && !qteVar.y)) {
                                                                    qteVar.v = j;
                                                                    i14 = j;
                                                                } else {
                                                                    qteVar.v = i14;
                                                                    qteVar.y = true;
                                                                }
                                                                int i21 = qteVar.u;
                                                                if (i21 > i14) {
                                                                    qteVar.v = i21;
                                                                    qteVar.u = i14;
                                                                    qteVar.j = true;
                                                                }
                                                                pm.c4(qteVar.C);
                                                                qteVar.v();
                                                            }
                                                        }
                                                    }
                                                }
                                                qteVar.E();
                                            }
                                        }
                                        qteVar.T(qteVar.b0);
                                    }
                                }
                                z = false;
                                if (z4) {
                                }
                                if (!qteVar.N) {
                                }
                                qteVar.O = z4;
                                if (z4) {
                                }
                                i4 = (int) (f + f2);
                                j = qteVar.j(i5, i4, qteVar.a, qteVar.b, qteVar.W, false);
                                if (j >= 0) {
                                }
                                qteVar.T(qteVar.b0);
                            }
                        }
                        return true;
                    }
                }
                return qteVar.i;
            }
            qteVar.u();
            if (qteVar.i && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            qteVar.i = false;
            qteVar.R = false;
            qteVar.k = false;
            if (qteVar.w()) {
                qteVar.C.invalidate();
                pm.r(x7bVar);
                pm.h3(x7bVar);
                qteVar.S();
            }
            if (qteVar.N) {
                qteVar.N = false;
                pm.r(cteVar);
            }
            return qteVar.i;
        }
        return false;
    }
}
