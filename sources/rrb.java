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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class rrb extends View {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    Path e;
    public final ArrayList f;
    public float h;
    public float n;
    public final /* synthetic */ srb r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rrb(srb srbVar, Context context) {
        super(context);
        this.r = srbVar;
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
        srb srbVar = this.r;
        if (srbVar.w() && !srbVar.i) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
                this.d = System.currentTimeMillis();
            } else if (action == 1 && System.currentTimeMillis() - this.d < 200 && aze.b((int) this.b, (int) this.c, (int) motionEvent.getX(), (int) motionEvent.getY()) < srbVar.m) {
                srbVar.J(motionEvent.getRawX(), motionEvent.getRawY());
                srbVar.t();
                srbVar.e(false);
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
        srb srbVar = this.r;
        if (!srbVar.i0 || (viewGroup = srbVar.F) == null) {
            return;
        }
        viewGroup.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [android.view.View, rrb] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        pbb pbbVar;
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
        srb srbVar = this.r;
        pbb pbbVar2 = srbVar.m0;
        OvershootInterpolator overshootInterpolator = srbVar.c0;
        RectF rectF = srbVar.S;
        RectF rectF2 = srbVar.T;
        fk2 fk2Var = srbVar.a0;
        if (srbVar.w()) {
            int M = gl.M(22.0f);
            int i3 = srbVar.x;
            srbVar.M();
            nrb nrbVar = srbVar.W;
            Paint paint = this.a;
            if (nrbVar != null) {
                canvas.save();
                int[] k = srbVar.k();
                f = 2.0f;
                float f3 = k[1] + srbVar.b;
                c = 1;
                float f4 = k[0] + srbVar.a;
                canvas.translate(f4, f3);
                nrb nrbVar2 = srbVar.W;
                f2 = 8.0f;
                z77 messageObject = nrbVar2 instanceof yc2 ? ((yc2) nrbVar2).getMessageObject() : null;
                if (messageObject == null || !messageObject.O3()) {
                    paint.setColor(srbVar.s(etb.mg));
                } else {
                    paint.setColor(srbVar.s(etb.Nc));
                }
                int length = srbVar.r(srbVar.W, false).length();
                int i4 = srbVar.v;
                if (i4 >= 0 && i4 <= length) {
                    srbVar.h(i4, fk2Var, false);
                    Layout layout = (Layout) fk2Var.d;
                    if (layout != null) {
                        boolean z3 = false;
                        int i5 = srbVar.v - fk2Var.a;
                        int length2 = layout.getText().length();
                        if (i5 > length2) {
                            i5 = length2;
                        }
                        int lineForOffset = layout.getLineForOffset(i5);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i5);
                        pbbVar = pbbVar2;
                        int lineBottom = (int) (layout.getLineBottom(lineForOffset) + fk2Var.b);
                        float f5 = primaryHorizontal + fk2Var.c;
                        Rect rect = (Rect) fk2Var.e;
                        if (rect != null) {
                            f5 = rect.right - srbVar.a;
                            lineBottom = rect.bottom - srbVar.b;
                            isRtlCharAt2 = false;
                        } else {
                            isRtlCharAt2 = layout.isRtlCharAt(srbVar.v);
                        }
                        float f6 = lineBottom;
                        float f7 = f3 + f6;
                        if (f7 <= srbVar.d0 + i3 || f7 >= srbVar.F.getMeasuredHeight()) {
                            i = i3;
                            rectF2.setEmpty();
                            z = z3;
                        } else if (isRtlCharAt2) {
                            i = i3;
                            canvas.save();
                            float f8 = M;
                            canvas.translate(f5 - f8, f6);
                            float interpolation = overshootInterpolator.getInterpolation(srbVar.V);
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
                            float interpolation2 = overshootInterpolator.getInterpolation(srbVar.V);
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
                pbbVar = pbbVar2;
                i = i3;
                z = false;
                i2 = z ? 1 : 0;
                z2 = z;
                canvas.restore();
                r19 = z2;
            } else {
                pbbVar = pbbVar2;
                i = i3;
                c = 1;
                r19 = 0;
                f = 2.0f;
                f2 = 8.0f;
                i2 = 0;
            }
            srbVar.N();
            if (srbVar.W != null) {
                canvas.save();
                int[] k2 = srbVar.k();
                float f14 = k2[c] + srbVar.b;
                float f15 = k2[r19] + srbVar.a;
                canvas.translate(f15, f14);
                boolean z4 = r19;
                int length3 = srbVar.r(srbVar.W, z4).length();
                int i6 = srbVar.u;
                if (i6 >= 0 && i6 <= length3) {
                    srbVar.h(i6, fk2Var, z4);
                    Layout layout2 = (Layout) fk2Var.d;
                    if (layout2 != null) {
                        int i7 = srbVar.u - fk2Var.a;
                        int lineForOffset2 = layout2.getLineForOffset(i7);
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(i7);
                        int lineBottom2 = (int) (layout2.getLineBottom(lineForOffset2) + fk2Var.b);
                        float f16 = primaryHorizontal2 + fk2Var.c;
                        Rect rect2 = (Rect) fk2Var.e;
                        if (rect2 != null) {
                            f16 = rect2.left - srbVar.a;
                            lineBottom2 = rect2.bottom - srbVar.b;
                            isRtlCharAt = false;
                        } else {
                            isRtlCharAt = layout2.isRtlCharAt(srbVar.u);
                        }
                        float f17 = lineBottom2;
                        float f18 = f14 + f17;
                        if (f18 <= i + srbVar.d0 || f18 >= srbVar.F.getMeasuredHeight()) {
                            if (f18 > 0.0f && f18 - srbVar.l() < srbVar.F.getMeasuredHeight()) {
                                i2++;
                            }
                            rectF.setEmpty();
                        } else if (isRtlCharAt) {
                            canvas.save();
                            canvas.translate(f16, f17);
                            float interpolation3 = overshootInterpolator.getInterpolation(srbVar.V);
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
                            float interpolation4 = overshootInterpolator.getInterpolation(srbVar.V);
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
            if (i2 != 0 && srbVar.i) {
                if (!srbVar.j) {
                    srbVar.M();
                }
                srbVar.T(srbVar.b0);
                if (srbVar.I != srbVar.H || srbVar.L != srbVar.K) {
                    invalidate();
                }
            }
            if (!srbVar.Q) {
                gl.r(pbbVar);
                gl.d3(pbbVar);
            }
            an4 an4Var = srbVar.Y;
            if (an4Var != null) {
                an4Var.invalidateContentRect();
                an4 an4Var2 = srbVar.Y;
                if (an4Var2 != null) {
                    an4Var2.c();
                }
            }
            if (srbVar.k) {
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
        srb srbVar = this.r;
        pbb pbbVar = srbVar.m0;
        drb drbVar = srbVar.e0;
        fk2 fk2Var = srbVar.a0;
        boolean z2 = false;
        if (srbVar.w()) {
            if (motionEvent.getPointerCount() > 1) {
                return srbVar.i;
            }
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int i = srbVar.b0 - x;
            srbVar.b0 = x;
            int action = motionEvent.getAction();
            if (action == 0) {
                if (!srbVar.i) {
                    float f3 = x;
                    float f4 = y;
                    if (srbVar.S.contains(f3, f4)) {
                        srbVar.N();
                        if (srbVar.W != null) {
                            srbVar.i = true;
                            srbVar.j = true;
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A = srbVar.A(srbVar.u);
                            float l = srbVar.l() / 2;
                            int[] k = srbVar.k();
                            if (srbVar.h0) {
                                srbVar.f = ((A[0] + srbVar.a) + k[0]) - x;
                            } else {
                                srbVar.f = 0.0f;
                            }
                            srbVar.g = (((A[1] + srbVar.b) + k[1]) - y) - l;
                            srbVar.t();
                            srbVar.C.invalidate();
                            return true;
                        }
                    } else {
                        if (!srbVar.T.contains(f3, f4)) {
                            srbVar.i = false;
                            srbVar.e = true;
                            return srbVar.i;
                        }
                        srbVar.M();
                        if (srbVar.W != null) {
                            srbVar.i = true;
                            srbVar.j = false;
                            ViewParent parent3 = getParent();
                            if (parent3 != null) {
                                parent3.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A2 = srbVar.A(srbVar.v);
                            float l2 = srbVar.l() / 2;
                            int[] k2 = srbVar.k();
                            srbVar.f = ((A2[0] + srbVar.a) + k2[0]) - x;
                            srbVar.g = (((A2[1] + srbVar.b) + k2[1]) - y) - l2;
                            srbVar.T(srbVar.b0);
                            srbVar.t();
                            srbVar.C.invalidate();
                            return true;
                        }
                    }
                }
                return true;
            }
            if (action != 1) {
                if (action == 2) {
                    if (srbVar.i) {
                        if (srbVar.j) {
                            srbVar.N();
                        } else {
                            srbVar.M();
                        }
                        if (srbVar.W == null) {
                            return srbVar.i;
                        }
                        int i2 = (int) (x + srbVar.f);
                        int i3 = (int) (y + srbVar.g);
                        boolean O = srbVar.O(i2, i3);
                        if (srbVar.W != null) {
                            if (srbVar.j) {
                                srbVar.h(srbVar.u, fk2Var, false);
                            } else {
                                srbVar.h(srbVar.v, fk2Var, false);
                            }
                            if (((Layout) fk2Var.d) != null) {
                                float f5 = fk2Var.b;
                                nrb nrbVar = srbVar.W;
                                int[] k3 = srbVar.k();
                                int i4 = i3 - k3[1];
                                int i5 = i2 - k3[0];
                                boolean z3 = srbVar.E != null;
                                boolean z4 = z3 && y - srbVar.m > srbVar.F.getMeasuredHeight() - srbVar.n() && (srbVar.j0 || srbVar.Z || srbVar.W.getBottom() > srbVar.F.getMeasuredHeight() - srbVar.n());
                                if (z3) {
                                    if (y < srbVar.o() + ((View) srbVar.F.getParent()).getTop() && (srbVar.Z || srbVar.W.getTop() < srbVar.o())) {
                                        z = true;
                                        if (!z4 || z) {
                                            if (!srbVar.N) {
                                                srbVar.N = true;
                                                gl.d3(drbVar);
                                            }
                                            srbVar.O = z4;
                                            if (z4) {
                                                f = -srbVar.W.getTop();
                                                f2 = srbVar.g;
                                            } else {
                                                f = srbVar.F.getMeasuredHeight() - srbVar.W.getTop();
                                                f2 = srbVar.g;
                                            }
                                            i4 = (int) (f + f2);
                                        } else if (srbVar.N) {
                                            srbVar.N = false;
                                            gl.r(drbVar);
                                        }
                                        j = srbVar.j(i5, i4, srbVar.a, srbVar.b, srbVar.W, false);
                                        if (j >= 0) {
                                            if (srbVar.R) {
                                                if (!O) {
                                                    if (j < srbVar.u) {
                                                        srbVar.R = false;
                                                        srbVar.j = true;
                                                        srbVar.t();
                                                    } else if (j > srbVar.v) {
                                                        srbVar.R = false;
                                                        srbVar.j = false;
                                                        srbVar.t();
                                                    }
                                                }
                                            }
                                            if (srbVar.j) {
                                                if (srbVar.u != j && srbVar.b(j)) {
                                                    CharSequence r = srbVar.r(srbVar.W, false);
                                                    srbVar.h(j, fk2Var, false);
                                                    Layout layout = (Layout) fk2Var.d;
                                                    srbVar.h(srbVar.u, fk2Var, false);
                                                    Layout layout2 = (Layout) fk2Var.d;
                                                    if (layout != null && layout2 != null) {
                                                        int i6 = j;
                                                        while (true) {
                                                            int i7 = i6 - 1;
                                                            if (i7 < 0 || !srb.x(r.charAt(i7))) {
                                                                break;
                                                            }
                                                            i6--;
                                                        }
                                                        int lineForOffset = layout2.getLineForOffset(i6);
                                                        int lineForOffset2 = layout2.getLineForOffset(srbVar.u);
                                                        int lineForOffset3 = layout2.getLineForOffset(j);
                                                        if (O || layout != layout2 || (lineForOffset3 != layout2.getLineForOffset(srbVar.u) && lineForOffset3 == lineForOffset)) {
                                                            srbVar.z(j, i6, O, srbVar.a0.b, f5, nrbVar);
                                                            gl.X3(srbVar.C);
                                                            srbVar.v();
                                                        } else if (-1 == layout2.getParagraphDirection(layout2.getLineForOffset(j)) || layout2.isRtlCharAt(j) || lineForOffset != lineForOffset2 || lineForOffset3 != lineForOffset) {
                                                            srbVar.u = j;
                                                            int i8 = srbVar.v;
                                                            if (j > i8) {
                                                                srbVar.v = j;
                                                                srbVar.u = i8;
                                                                srbVar.j = false;
                                                            }
                                                            gl.X3(srbVar.C);
                                                            srbVar.v();
                                                        } else {
                                                            int i9 = j;
                                                            while (true) {
                                                                int i10 = i9 + 1;
                                                                if (i10 >= r.length() || !srb.x(r.charAt(i10))) {
                                                                    break;
                                                                }
                                                                i9 = i10;
                                                            }
                                                            int abs = Math.abs(j - i6);
                                                            int abs2 = Math.abs(j - i9);
                                                            if (srbVar.y) {
                                                                srbVar.y = i >= 0;
                                                            }
                                                            int i11 = j - 1;
                                                            boolean z5 = i11 > 0 && srb.x(r.charAt(i11));
                                                            if (j >= r.length()) {
                                                                j = r.length();
                                                                charAt = '\n';
                                                            } else {
                                                                charAt = r.charAt(j);
                                                            }
                                                            if (srbVar.u >= r.length()) {
                                                                srbVar.u = r.length();
                                                                charAt2 = '\n';
                                                            } else {
                                                                charAt2 = r.charAt(srbVar.u);
                                                            }
                                                            int i12 = srbVar.u;
                                                            if ((j < i12 && abs < abs2) || ((j > i12 && i < 0) || !srb.x(charAt) || ((srb.x(charAt2) && !srbVar.y) || j == 0 || !z5 || charAt2 == '\n'))) {
                                                                if (!srbVar.y || j != 1) {
                                                                    if (j >= srbVar.u || !srb.x(charAt) || ((srb.x(charAt2) && !srbVar.y) || charAt2 == '\n')) {
                                                                        srbVar.u = j;
                                                                        i6 = j;
                                                                    } else {
                                                                        srbVar.u = i6;
                                                                        srbVar.y = true;
                                                                    }
                                                                    int i13 = srbVar.v;
                                                                    if (i6 > i13) {
                                                                        srbVar.v = i6;
                                                                        srbVar.u = i13;
                                                                        srbVar.j = false;
                                                                    }
                                                                    gl.X3(srbVar.C);
                                                                    srbVar.v();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                srbVar.E();
                                            } else {
                                                if (j != srbVar.v && srbVar.b(j)) {
                                                    CharSequence r2 = srbVar.r(srbVar.W, false);
                                                    int i14 = j;
                                                    while (i14 < r2.length() && srb.x(r2.charAt(i14))) {
                                                        i14++;
                                                    }
                                                    srbVar.h(j, fk2Var, false);
                                                    Layout layout3 = (Layout) fk2Var.d;
                                                    srbVar.h(srbVar.v, fk2Var, false);
                                                    Layout layout4 = (Layout) fk2Var.d;
                                                    if (layout3 != null && layout4 != null) {
                                                        if (j > r2.length()) {
                                                            j = r2.length();
                                                        }
                                                        int lineForOffset4 = layout4.getLineForOffset(i14);
                                                        int lineForOffset5 = layout4.getLineForOffset(srbVar.v);
                                                        int lineForOffset6 = layout4.getLineForOffset(j);
                                                        if (O || layout3 != layout4 || (lineForOffset6 != layout4.getLineForOffset(srbVar.v) && lineForOffset6 == lineForOffset4)) {
                                                            srbVar.z(j, i14, O, srbVar.a0.b, f5, nrbVar);
                                                            gl.X3(srbVar.C);
                                                            srbVar.v();
                                                        } else if (-1 == layout4.getParagraphDirection(layout4.getLineForOffset(j)) || layout4.isRtlCharAt(j) || lineForOffset5 != lineForOffset4 || lineForOffset6 != lineForOffset4) {
                                                            srbVar.v = j;
                                                            int i15 = srbVar.u;
                                                            if (i15 > j) {
                                                                srbVar.v = i15;
                                                                srbVar.u = j;
                                                                srbVar.j = true;
                                                            }
                                                            gl.X3(srbVar.C);
                                                            srbVar.v();
                                                        } else {
                                                            int i16 = j;
                                                            while (true) {
                                                                int i17 = i16 - 1;
                                                                if (i17 < 0 || !srb.x(r2.charAt(i17))) {
                                                                    break;
                                                                }
                                                                i16--;
                                                            }
                                                            int abs3 = Math.abs(j - i14);
                                                            int abs4 = Math.abs(j - i16);
                                                            int i18 = j - 1;
                                                            boolean z6 = i18 > 0 && srb.x(r2.charAt(i18));
                                                            if (srbVar.y) {
                                                                srbVar.y = i <= 0;
                                                            }
                                                            int i19 = srbVar.v;
                                                            if (i19 > 0 && srb.x(r2.charAt(i19 - 1))) {
                                                                z2 = true;
                                                            }
                                                            int i20 = srbVar.v;
                                                            if ((j > i20 && abs3 <= abs4) || ((j < i20 && i > 0) || !z6 || (z2 && !srbVar.y))) {
                                                                if (j <= i20 || !z6 || (z2 && !srbVar.y)) {
                                                                    srbVar.v = j;
                                                                    i14 = j;
                                                                } else {
                                                                    srbVar.v = i14;
                                                                    srbVar.y = true;
                                                                }
                                                                int i21 = srbVar.u;
                                                                if (i21 > i14) {
                                                                    srbVar.v = i21;
                                                                    srbVar.u = i14;
                                                                    srbVar.j = true;
                                                                }
                                                                gl.X3(srbVar.C);
                                                                srbVar.v();
                                                            }
                                                        }
                                                    }
                                                }
                                                srbVar.E();
                                            }
                                        }
                                        srbVar.T(srbVar.b0);
                                    }
                                }
                                z = false;
                                if (z4) {
                                }
                                if (!srbVar.N) {
                                }
                                srbVar.O = z4;
                                if (z4) {
                                }
                                i4 = (int) (f + f2);
                                j = srbVar.j(i5, i4, srbVar.a, srbVar.b, srbVar.W, false);
                                if (j >= 0) {
                                }
                                srbVar.T(srbVar.b0);
                            }
                        }
                        return true;
                    }
                }
                return srbVar.i;
            }
            srbVar.u();
            if (srbVar.i && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            srbVar.i = false;
            srbVar.R = false;
            srbVar.k = false;
            if (srbVar.w()) {
                srbVar.C.invalidate();
                gl.r(pbbVar);
                gl.d3(pbbVar);
                srbVar.S();
            }
            if (srbVar.N) {
                srbVar.N = false;
                gl.r(drbVar);
            }
            return srbVar.i;
        }
        return false;
    }
}
