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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class prb extends View {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    Path e;
    public final ArrayList f;
    public float h;
    public float n;
    public final /* synthetic */ qrb r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public prb(qrb qrbVar, Context context) {
        super(context);
        this.r = qrbVar;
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
        qrb qrbVar = this.r;
        if (qrbVar.w() && !qrbVar.i) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
                this.d = System.currentTimeMillis();
            } else if (action == 1 && System.currentTimeMillis() - this.d < 200 && zye.b((int) this.b, (int) this.c, (int) motionEvent.getX(), (int) motionEvent.getY()) < qrbVar.m) {
                qrbVar.J(motionEvent.getRawX(), motionEvent.getRawY());
                qrbVar.t();
                qrbVar.e(false);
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
        qrb qrbVar = this.r;
        if (!qrbVar.i0 || (viewGroup = qrbVar.F) == null) {
            return;
        }
        viewGroup.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [android.view.View, prb] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ubb ubbVar;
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
        qrb qrbVar = this.r;
        ubb ubbVar2 = qrbVar.m0;
        OvershootInterpolator overshootInterpolator = qrbVar.c0;
        RectF rectF = qrbVar.S;
        RectF rectF2 = qrbVar.T;
        fk2 fk2Var = qrbVar.a0;
        if (qrbVar.w()) {
            int M = gl.M(22.0f);
            int i3 = qrbVar.x;
            qrbVar.M();
            lrb lrbVar = qrbVar.W;
            Paint paint = this.a;
            if (lrbVar != null) {
                canvas.save();
                int[] k = qrbVar.k();
                f = 2.0f;
                float f3 = k[1] + qrbVar.b;
                c = 1;
                float f4 = k[0] + qrbVar.a;
                canvas.translate(f4, f3);
                lrb lrbVar2 = qrbVar.W;
                f2 = 8.0f;
                a87 messageObject = lrbVar2 instanceof yc2 ? ((yc2) lrbVar2).getMessageObject() : null;
                if (messageObject == null || !messageObject.O3()) {
                    paint.setColor(qrbVar.s(ctb.mg));
                } else {
                    paint.setColor(qrbVar.s(ctb.Nc));
                }
                int length = qrbVar.r(qrbVar.W, false).length();
                int i4 = qrbVar.v;
                if (i4 >= 0 && i4 <= length) {
                    qrbVar.h(i4, fk2Var, false);
                    Layout layout = (Layout) fk2Var.d;
                    if (layout != null) {
                        boolean z3 = false;
                        int i5 = qrbVar.v - fk2Var.a;
                        int length2 = layout.getText().length();
                        if (i5 > length2) {
                            i5 = length2;
                        }
                        int lineForOffset = layout.getLineForOffset(i5);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i5);
                        ubbVar = ubbVar2;
                        int lineBottom = (int) (layout.getLineBottom(lineForOffset) + fk2Var.b);
                        float f5 = primaryHorizontal + fk2Var.c;
                        Rect rect = (Rect) fk2Var.e;
                        if (rect != null) {
                            f5 = rect.right - qrbVar.a;
                            lineBottom = rect.bottom - qrbVar.b;
                            isRtlCharAt2 = false;
                        } else {
                            isRtlCharAt2 = layout.isRtlCharAt(qrbVar.v);
                        }
                        float f6 = lineBottom;
                        float f7 = f3 + f6;
                        if (f7 <= qrbVar.d0 + i3 || f7 >= qrbVar.F.getMeasuredHeight()) {
                            i = i3;
                            rectF2.setEmpty();
                            z = z3;
                        } else if (isRtlCharAt2) {
                            i = i3;
                            canvas.save();
                            float f8 = M;
                            canvas.translate(f5 - f8, f6);
                            float interpolation = overshootInterpolator.getInterpolation(qrbVar.V);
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
                            float interpolation2 = overshootInterpolator.getInterpolation(qrbVar.V);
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
                ubbVar = ubbVar2;
                i = i3;
                z = false;
                i2 = z ? 1 : 0;
                z2 = z;
                canvas.restore();
                r19 = z2;
            } else {
                ubbVar = ubbVar2;
                i = i3;
                c = 1;
                r19 = 0;
                f = 2.0f;
                f2 = 8.0f;
                i2 = 0;
            }
            qrbVar.N();
            if (qrbVar.W != null) {
                canvas.save();
                int[] k2 = qrbVar.k();
                float f14 = k2[c] + qrbVar.b;
                float f15 = k2[r19] + qrbVar.a;
                canvas.translate(f15, f14);
                boolean z4 = r19;
                int length3 = qrbVar.r(qrbVar.W, z4).length();
                int i6 = qrbVar.u;
                if (i6 >= 0 && i6 <= length3) {
                    qrbVar.h(i6, fk2Var, z4);
                    Layout layout2 = (Layout) fk2Var.d;
                    if (layout2 != null) {
                        int i7 = qrbVar.u - fk2Var.a;
                        int lineForOffset2 = layout2.getLineForOffset(i7);
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(i7);
                        int lineBottom2 = (int) (layout2.getLineBottom(lineForOffset2) + fk2Var.b);
                        float f16 = primaryHorizontal2 + fk2Var.c;
                        Rect rect2 = (Rect) fk2Var.e;
                        if (rect2 != null) {
                            f16 = rect2.left - qrbVar.a;
                            lineBottom2 = rect2.bottom - qrbVar.b;
                            isRtlCharAt = false;
                        } else {
                            isRtlCharAt = layout2.isRtlCharAt(qrbVar.u);
                        }
                        float f17 = lineBottom2;
                        float f18 = f14 + f17;
                        if (f18 <= i + qrbVar.d0 || f18 >= qrbVar.F.getMeasuredHeight()) {
                            if (f18 > 0.0f && f18 - qrbVar.l() < qrbVar.F.getMeasuredHeight()) {
                                i2++;
                            }
                            rectF.setEmpty();
                        } else if (isRtlCharAt) {
                            canvas.save();
                            canvas.translate(f16, f17);
                            float interpolation3 = overshootInterpolator.getInterpolation(qrbVar.V);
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
                            float interpolation4 = overshootInterpolator.getInterpolation(qrbVar.V);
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
            if (i2 != 0 && qrbVar.i) {
                if (!qrbVar.j) {
                    qrbVar.M();
                }
                qrbVar.T(qrbVar.b0);
                if (qrbVar.I != qrbVar.H || qrbVar.L != qrbVar.K) {
                    invalidate();
                }
            }
            if (!qrbVar.Q) {
                gl.r(ubbVar);
                gl.d3(ubbVar);
            }
            bn4 bn4Var = qrbVar.Y;
            if (bn4Var != null) {
                bn4Var.invalidateContentRect();
                bn4 bn4Var2 = qrbVar.Y;
                if (bn4Var2 != null) {
                    bn4Var2.c();
                }
            }
            if (qrbVar.k) {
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
        qrb qrbVar = this.r;
        ubb ubbVar = qrbVar.m0;
        brb brbVar = qrbVar.e0;
        fk2 fk2Var = qrbVar.a0;
        boolean z2 = false;
        if (qrbVar.w()) {
            if (motionEvent.getPointerCount() > 1) {
                return qrbVar.i;
            }
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int i = qrbVar.b0 - x;
            qrbVar.b0 = x;
            int action = motionEvent.getAction();
            if (action == 0) {
                if (!qrbVar.i) {
                    float f3 = x;
                    float f4 = y;
                    if (qrbVar.S.contains(f3, f4)) {
                        qrbVar.N();
                        if (qrbVar.W != null) {
                            qrbVar.i = true;
                            qrbVar.j = true;
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A = qrbVar.A(qrbVar.u);
                            float l = qrbVar.l() / 2;
                            int[] k = qrbVar.k();
                            if (qrbVar.h0) {
                                qrbVar.f = ((A[0] + qrbVar.a) + k[0]) - x;
                            } else {
                                qrbVar.f = 0.0f;
                            }
                            qrbVar.g = (((A[1] + qrbVar.b) + k[1]) - y) - l;
                            qrbVar.t();
                            qrbVar.C.invalidate();
                            return true;
                        }
                    } else {
                        if (!qrbVar.T.contains(f3, f4)) {
                            qrbVar.i = false;
                            qrbVar.e = true;
                            return qrbVar.i;
                        }
                        qrbVar.M();
                        if (qrbVar.W != null) {
                            qrbVar.i = true;
                            qrbVar.j = false;
                            ViewParent parent3 = getParent();
                            if (parent3 != null) {
                                parent3.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A2 = qrbVar.A(qrbVar.v);
                            float l2 = qrbVar.l() / 2;
                            int[] k2 = qrbVar.k();
                            qrbVar.f = ((A2[0] + qrbVar.a) + k2[0]) - x;
                            qrbVar.g = (((A2[1] + qrbVar.b) + k2[1]) - y) - l2;
                            qrbVar.T(qrbVar.b0);
                            qrbVar.t();
                            qrbVar.C.invalidate();
                            return true;
                        }
                    }
                }
                return true;
            }
            if (action != 1) {
                if (action == 2) {
                    if (qrbVar.i) {
                        if (qrbVar.j) {
                            qrbVar.N();
                        } else {
                            qrbVar.M();
                        }
                        if (qrbVar.W == null) {
                            return qrbVar.i;
                        }
                        int i2 = (int) (x + qrbVar.f);
                        int i3 = (int) (y + qrbVar.g);
                        boolean O = qrbVar.O(i2, i3);
                        if (qrbVar.W != null) {
                            if (qrbVar.j) {
                                qrbVar.h(qrbVar.u, fk2Var, false);
                            } else {
                                qrbVar.h(qrbVar.v, fk2Var, false);
                            }
                            if (((Layout) fk2Var.d) != null) {
                                float f5 = fk2Var.b;
                                lrb lrbVar = qrbVar.W;
                                int[] k3 = qrbVar.k();
                                int i4 = i3 - k3[1];
                                int i5 = i2 - k3[0];
                                boolean z3 = qrbVar.E != null;
                                boolean z4 = z3 && y - qrbVar.m > qrbVar.F.getMeasuredHeight() - qrbVar.n() && (qrbVar.j0 || qrbVar.Z || qrbVar.W.getBottom() > qrbVar.F.getMeasuredHeight() - qrbVar.n());
                                if (z3) {
                                    if (y < qrbVar.o() + ((View) qrbVar.F.getParent()).getTop() && (qrbVar.Z || qrbVar.W.getTop() < qrbVar.o())) {
                                        z = true;
                                        if (!z4 || z) {
                                            if (!qrbVar.N) {
                                                qrbVar.N = true;
                                                gl.d3(brbVar);
                                            }
                                            qrbVar.O = z4;
                                            if (z4) {
                                                f = -qrbVar.W.getTop();
                                                f2 = qrbVar.g;
                                            } else {
                                                f = qrbVar.F.getMeasuredHeight() - qrbVar.W.getTop();
                                                f2 = qrbVar.g;
                                            }
                                            i4 = (int) (f + f2);
                                        } else if (qrbVar.N) {
                                            qrbVar.N = false;
                                            gl.r(brbVar);
                                        }
                                        j = qrbVar.j(i5, i4, qrbVar.a, qrbVar.b, qrbVar.W, false);
                                        if (j >= 0) {
                                            if (qrbVar.R) {
                                                if (!O) {
                                                    if (j < qrbVar.u) {
                                                        qrbVar.R = false;
                                                        qrbVar.j = true;
                                                        qrbVar.t();
                                                    } else if (j > qrbVar.v) {
                                                        qrbVar.R = false;
                                                        qrbVar.j = false;
                                                        qrbVar.t();
                                                    }
                                                }
                                            }
                                            if (qrbVar.j) {
                                                if (qrbVar.u != j && qrbVar.b(j)) {
                                                    CharSequence r = qrbVar.r(qrbVar.W, false);
                                                    qrbVar.h(j, fk2Var, false);
                                                    Layout layout = (Layout) fk2Var.d;
                                                    qrbVar.h(qrbVar.u, fk2Var, false);
                                                    Layout layout2 = (Layout) fk2Var.d;
                                                    if (layout != null && layout2 != null) {
                                                        int i6 = j;
                                                        while (true) {
                                                            int i7 = i6 - 1;
                                                            if (i7 < 0 || !qrb.x(r.charAt(i7))) {
                                                                break;
                                                            }
                                                            i6--;
                                                        }
                                                        int lineForOffset = layout2.getLineForOffset(i6);
                                                        int lineForOffset2 = layout2.getLineForOffset(qrbVar.u);
                                                        int lineForOffset3 = layout2.getLineForOffset(j);
                                                        if (O || layout != layout2 || (lineForOffset3 != layout2.getLineForOffset(qrbVar.u) && lineForOffset3 == lineForOffset)) {
                                                            qrbVar.z(j, i6, O, qrbVar.a0.b, f5, lrbVar);
                                                            gl.X3(qrbVar.C);
                                                            qrbVar.v();
                                                        } else if (-1 == layout2.getParagraphDirection(layout2.getLineForOffset(j)) || layout2.isRtlCharAt(j) || lineForOffset != lineForOffset2 || lineForOffset3 != lineForOffset) {
                                                            qrbVar.u = j;
                                                            int i8 = qrbVar.v;
                                                            if (j > i8) {
                                                                qrbVar.v = j;
                                                                qrbVar.u = i8;
                                                                qrbVar.j = false;
                                                            }
                                                            gl.X3(qrbVar.C);
                                                            qrbVar.v();
                                                        } else {
                                                            int i9 = j;
                                                            while (true) {
                                                                int i10 = i9 + 1;
                                                                if (i10 >= r.length() || !qrb.x(r.charAt(i10))) {
                                                                    break;
                                                                }
                                                                i9 = i10;
                                                            }
                                                            int abs = Math.abs(j - i6);
                                                            int abs2 = Math.abs(j - i9);
                                                            if (qrbVar.y) {
                                                                qrbVar.y = i >= 0;
                                                            }
                                                            int i11 = j - 1;
                                                            boolean z5 = i11 > 0 && qrb.x(r.charAt(i11));
                                                            if (j >= r.length()) {
                                                                j = r.length();
                                                                charAt = '\n';
                                                            } else {
                                                                charAt = r.charAt(j);
                                                            }
                                                            if (qrbVar.u >= r.length()) {
                                                                qrbVar.u = r.length();
                                                                charAt2 = '\n';
                                                            } else {
                                                                charAt2 = r.charAt(qrbVar.u);
                                                            }
                                                            int i12 = qrbVar.u;
                                                            if ((j < i12 && abs < abs2) || ((j > i12 && i < 0) || !qrb.x(charAt) || ((qrb.x(charAt2) && !qrbVar.y) || j == 0 || !z5 || charAt2 == '\n'))) {
                                                                if (!qrbVar.y || j != 1) {
                                                                    if (j >= qrbVar.u || !qrb.x(charAt) || ((qrb.x(charAt2) && !qrbVar.y) || charAt2 == '\n')) {
                                                                        qrbVar.u = j;
                                                                        i6 = j;
                                                                    } else {
                                                                        qrbVar.u = i6;
                                                                        qrbVar.y = true;
                                                                    }
                                                                    int i13 = qrbVar.v;
                                                                    if (i6 > i13) {
                                                                        qrbVar.v = i6;
                                                                        qrbVar.u = i13;
                                                                        qrbVar.j = false;
                                                                    }
                                                                    gl.X3(qrbVar.C);
                                                                    qrbVar.v();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                qrbVar.E();
                                            } else {
                                                if (j != qrbVar.v && qrbVar.b(j)) {
                                                    CharSequence r2 = qrbVar.r(qrbVar.W, false);
                                                    int i14 = j;
                                                    while (i14 < r2.length() && qrb.x(r2.charAt(i14))) {
                                                        i14++;
                                                    }
                                                    qrbVar.h(j, fk2Var, false);
                                                    Layout layout3 = (Layout) fk2Var.d;
                                                    qrbVar.h(qrbVar.v, fk2Var, false);
                                                    Layout layout4 = (Layout) fk2Var.d;
                                                    if (layout3 != null && layout4 != null) {
                                                        if (j > r2.length()) {
                                                            j = r2.length();
                                                        }
                                                        int lineForOffset4 = layout4.getLineForOffset(i14);
                                                        int lineForOffset5 = layout4.getLineForOffset(qrbVar.v);
                                                        int lineForOffset6 = layout4.getLineForOffset(j);
                                                        if (O || layout3 != layout4 || (lineForOffset6 != layout4.getLineForOffset(qrbVar.v) && lineForOffset6 == lineForOffset4)) {
                                                            qrbVar.z(j, i14, O, qrbVar.a0.b, f5, lrbVar);
                                                            gl.X3(qrbVar.C);
                                                            qrbVar.v();
                                                        } else if (-1 == layout4.getParagraphDirection(layout4.getLineForOffset(j)) || layout4.isRtlCharAt(j) || lineForOffset5 != lineForOffset4 || lineForOffset6 != lineForOffset4) {
                                                            qrbVar.v = j;
                                                            int i15 = qrbVar.u;
                                                            if (i15 > j) {
                                                                qrbVar.v = i15;
                                                                qrbVar.u = j;
                                                                qrbVar.j = true;
                                                            }
                                                            gl.X3(qrbVar.C);
                                                            qrbVar.v();
                                                        } else {
                                                            int i16 = j;
                                                            while (true) {
                                                                int i17 = i16 - 1;
                                                                if (i17 < 0 || !qrb.x(r2.charAt(i17))) {
                                                                    break;
                                                                }
                                                                i16--;
                                                            }
                                                            int abs3 = Math.abs(j - i14);
                                                            int abs4 = Math.abs(j - i16);
                                                            int i18 = j - 1;
                                                            boolean z6 = i18 > 0 && qrb.x(r2.charAt(i18));
                                                            if (qrbVar.y) {
                                                                qrbVar.y = i <= 0;
                                                            }
                                                            int i19 = qrbVar.v;
                                                            if (i19 > 0 && qrb.x(r2.charAt(i19 - 1))) {
                                                                z2 = true;
                                                            }
                                                            int i20 = qrbVar.v;
                                                            if ((j > i20 && abs3 <= abs4) || ((j < i20 && i > 0) || !z6 || (z2 && !qrbVar.y))) {
                                                                if (j <= i20 || !z6 || (z2 && !qrbVar.y)) {
                                                                    qrbVar.v = j;
                                                                    i14 = j;
                                                                } else {
                                                                    qrbVar.v = i14;
                                                                    qrbVar.y = true;
                                                                }
                                                                int i21 = qrbVar.u;
                                                                if (i21 > i14) {
                                                                    qrbVar.v = i21;
                                                                    qrbVar.u = i14;
                                                                    qrbVar.j = true;
                                                                }
                                                                gl.X3(qrbVar.C);
                                                                qrbVar.v();
                                                            }
                                                        }
                                                    }
                                                }
                                                qrbVar.E();
                                            }
                                        }
                                        qrbVar.T(qrbVar.b0);
                                    }
                                }
                                z = false;
                                if (z4) {
                                }
                                if (!qrbVar.N) {
                                }
                                qrbVar.O = z4;
                                if (z4) {
                                }
                                i4 = (int) (f + f2);
                                j = qrbVar.j(i5, i4, qrbVar.a, qrbVar.b, qrbVar.W, false);
                                if (j >= 0) {
                                }
                                qrbVar.T(qrbVar.b0);
                            }
                        }
                        return true;
                    }
                }
                return qrbVar.i;
            }
            qrbVar.u();
            if (qrbVar.i && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            qrbVar.i = false;
            qrbVar.R = false;
            qrbVar.k = false;
            if (qrbVar.w()) {
                qrbVar.C.invalidate();
                gl.r(ubbVar);
                gl.d3(ubbVar);
                qrbVar.S();
            }
            if (qrbVar.N) {
                qrbVar.N = false;
                gl.r(brbVar);
            }
            return qrbVar.i;
        }
        return false;
    }
}
