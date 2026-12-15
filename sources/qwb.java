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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qwb extends View {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    Path e;
    public final ArrayList f;
    public float h;
    public float n;
    public final /* synthetic */ rwb r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qwb(rwb rwbVar, Context context) {
        super(context);
        this.r = rwbVar;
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
        rwb rwbVar = this.r;
        if (rwbVar.w() && !rwbVar.i) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
                this.d = System.currentTimeMillis();
            } else if (action == 1 && System.currentTimeMillis() - this.d < 200 && l4f.b((int) this.b, (int) this.c, (int) motionEvent.getX(), (int) motionEvent.getY()) < rwbVar.m) {
                rwbVar.J(motionEvent.getRawX(), motionEvent.getRawY());
                rwbVar.t();
                rwbVar.e(false);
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
        rwb rwbVar = this.r;
        if (!rwbVar.i0 || (viewGroup = rwbVar.F) == null) {
            return;
        }
        viewGroup.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [android.view.View, qwb] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        cub cubVar;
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
        rwb rwbVar = this.r;
        cub cubVar2 = rwbVar.m0;
        OvershootInterpolator overshootInterpolator = rwbVar.c0;
        RectF rectF = rwbVar.S;
        RectF rectF2 = rwbVar.T;
        nl2 nl2Var = rwbVar.a0;
        if (rwbVar.w()) {
            int M = bm.M(22.0f);
            int i3 = rwbVar.x;
            rwbVar.M();
            mwb mwbVar = rwbVar.W;
            Paint paint = this.a;
            if (mwbVar != null) {
                canvas.save();
                int[] k = rwbVar.k();
                f = 2.0f;
                float f3 = k[1] + rwbVar.b;
                c = 1;
                float f4 = k[0] + rwbVar.a;
                canvas.translate(f4, f3);
                mwb mwbVar2 = rwbVar.W;
                f2 = 8.0f;
                ab7 messageObject = mwbVar2 instanceof yd2 ? ((yd2) mwbVar2).getMessageObject() : null;
                if (messageObject == null || !messageObject.Q3()) {
                    paint.setColor(rwbVar.s(cyb.gg));
                } else {
                    paint.setColor(rwbVar.s(cyb.Hc));
                }
                int length = rwbVar.r(rwbVar.W, false).length();
                int i4 = rwbVar.v;
                if (i4 >= 0 && i4 <= length) {
                    rwbVar.h(i4, nl2Var, false);
                    Layout layout = (Layout) nl2Var.d;
                    if (layout != null) {
                        boolean z3 = false;
                        int i5 = rwbVar.v - nl2Var.a;
                        int length2 = layout.getText().length();
                        if (i5 > length2) {
                            i5 = length2;
                        }
                        int lineForOffset = layout.getLineForOffset(i5);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i5);
                        cubVar = cubVar2;
                        int lineBottom = (int) (layout.getLineBottom(lineForOffset) + nl2Var.b);
                        float f5 = primaryHorizontal + nl2Var.c;
                        Rect rect = (Rect) nl2Var.e;
                        if (rect != null) {
                            f5 = rect.right - rwbVar.a;
                            lineBottom = rect.bottom - rwbVar.b;
                            isRtlCharAt2 = false;
                        } else {
                            isRtlCharAt2 = layout.isRtlCharAt(rwbVar.v);
                        }
                        float f6 = lineBottom;
                        float f7 = f3 + f6;
                        if (f7 <= rwbVar.d0 + i3 || f7 >= rwbVar.F.getMeasuredHeight()) {
                            i = i3;
                            rectF2.setEmpty();
                            z = z3;
                        } else if (isRtlCharAt2) {
                            i = i3;
                            canvas.save();
                            float f8 = M;
                            canvas.translate(f5 - f8, f6);
                            float interpolation = overshootInterpolator.getInterpolation(rwbVar.V);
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
                            float interpolation2 = overshootInterpolator.getInterpolation(rwbVar.V);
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
                cubVar = cubVar2;
                i = i3;
                z = false;
                i2 = z ? 1 : 0;
                z2 = z;
                canvas.restore();
                r19 = z2;
            } else {
                cubVar = cubVar2;
                i = i3;
                c = 1;
                r19 = 0;
                f = 2.0f;
                f2 = 8.0f;
                i2 = 0;
            }
            rwbVar.N();
            if (rwbVar.W != null) {
                canvas.save();
                int[] k2 = rwbVar.k();
                float f14 = k2[c] + rwbVar.b;
                float f15 = k2[r19] + rwbVar.a;
                canvas.translate(f15, f14);
                boolean z4 = r19;
                int length3 = rwbVar.r(rwbVar.W, z4).length();
                int i6 = rwbVar.u;
                if (i6 >= 0 && i6 <= length3) {
                    rwbVar.h(i6, nl2Var, z4);
                    Layout layout2 = (Layout) nl2Var.d;
                    if (layout2 != null) {
                        int i7 = rwbVar.u - nl2Var.a;
                        int lineForOffset2 = layout2.getLineForOffset(i7);
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(i7);
                        int lineBottom2 = (int) (layout2.getLineBottom(lineForOffset2) + nl2Var.b);
                        float f16 = primaryHorizontal2 + nl2Var.c;
                        Rect rect2 = (Rect) nl2Var.e;
                        if (rect2 != null) {
                            f16 = rect2.left - rwbVar.a;
                            lineBottom2 = rect2.bottom - rwbVar.b;
                            isRtlCharAt = false;
                        } else {
                            isRtlCharAt = layout2.isRtlCharAt(rwbVar.u);
                        }
                        float f17 = lineBottom2;
                        float f18 = f14 + f17;
                        if (f18 <= i + rwbVar.d0 || f18 >= rwbVar.F.getMeasuredHeight()) {
                            if (f18 > 0.0f && f18 - rwbVar.l() < rwbVar.F.getMeasuredHeight()) {
                                i2++;
                            }
                            rectF.setEmpty();
                        } else if (isRtlCharAt) {
                            canvas.save();
                            canvas.translate(f16, f17);
                            float interpolation3 = overshootInterpolator.getInterpolation(rwbVar.V);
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
                            float interpolation4 = overshootInterpolator.getInterpolation(rwbVar.V);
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
            if (i2 != 0 && rwbVar.i) {
                if (!rwbVar.j) {
                    rwbVar.M();
                }
                rwbVar.T(rwbVar.b0);
                if (rwbVar.I != rwbVar.H || rwbVar.L != rwbVar.K) {
                    invalidate();
                }
            }
            if (!rwbVar.Q) {
                bm.r(cubVar);
                bm.f3(cubVar);
            }
            zo4 zo4Var = rwbVar.Y;
            if (zo4Var != null) {
                zo4Var.invalidateContentRect();
                zo4 zo4Var2 = rwbVar.Y;
                if (zo4Var2 != null) {
                    zo4Var2.c();
                }
            }
            if (rwbVar.k) {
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
        rwb rwbVar = this.r;
        cub cubVar = rwbVar.m0;
        cwb cwbVar = rwbVar.e0;
        nl2 nl2Var = rwbVar.a0;
        boolean z2 = false;
        if (rwbVar.w()) {
            if (motionEvent.getPointerCount() > 1) {
                return rwbVar.i;
            }
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int i = rwbVar.b0 - x;
            rwbVar.b0 = x;
            int action = motionEvent.getAction();
            if (action == 0) {
                if (!rwbVar.i) {
                    float f3 = x;
                    float f4 = y;
                    if (rwbVar.S.contains(f3, f4)) {
                        rwbVar.N();
                        if (rwbVar.W != null) {
                            rwbVar.i = true;
                            rwbVar.j = true;
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A = rwbVar.A(rwbVar.u);
                            float l = rwbVar.l() / 2;
                            int[] k = rwbVar.k();
                            if (rwbVar.h0) {
                                rwbVar.f = ((A[0] + rwbVar.a) + k[0]) - x;
                            } else {
                                rwbVar.f = 0.0f;
                            }
                            rwbVar.g = (((A[1] + rwbVar.b) + k[1]) - y) - l;
                            rwbVar.t();
                            rwbVar.C.invalidate();
                            return true;
                        }
                    } else {
                        if (!rwbVar.T.contains(f3, f4)) {
                            rwbVar.i = false;
                            rwbVar.e = true;
                            return rwbVar.i;
                        }
                        rwbVar.M();
                        if (rwbVar.W != null) {
                            rwbVar.i = true;
                            rwbVar.j = false;
                            ViewParent parent3 = getParent();
                            if (parent3 != null) {
                                parent3.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A2 = rwbVar.A(rwbVar.v);
                            float l2 = rwbVar.l() / 2;
                            int[] k2 = rwbVar.k();
                            rwbVar.f = ((A2[0] + rwbVar.a) + k2[0]) - x;
                            rwbVar.g = (((A2[1] + rwbVar.b) + k2[1]) - y) - l2;
                            rwbVar.T(rwbVar.b0);
                            rwbVar.t();
                            rwbVar.C.invalidate();
                            return true;
                        }
                    }
                }
                return true;
            }
            if (action != 1) {
                if (action == 2) {
                    if (rwbVar.i) {
                        if (rwbVar.j) {
                            rwbVar.N();
                        } else {
                            rwbVar.M();
                        }
                        if (rwbVar.W == null) {
                            return rwbVar.i;
                        }
                        int i2 = (int) (x + rwbVar.f);
                        int i3 = (int) (y + rwbVar.g);
                        boolean O = rwbVar.O(i2, i3);
                        if (rwbVar.W != null) {
                            if (rwbVar.j) {
                                rwbVar.h(rwbVar.u, nl2Var, false);
                            } else {
                                rwbVar.h(rwbVar.v, nl2Var, false);
                            }
                            if (((Layout) nl2Var.d) != null) {
                                float f5 = nl2Var.b;
                                mwb mwbVar = rwbVar.W;
                                int[] k3 = rwbVar.k();
                                int i4 = i3 - k3[1];
                                int i5 = i2 - k3[0];
                                boolean z3 = rwbVar.E != null;
                                boolean z4 = z3 && y - rwbVar.m > rwbVar.F.getMeasuredHeight() - rwbVar.n() && (rwbVar.j0 || rwbVar.Z || rwbVar.W.getBottom() > rwbVar.F.getMeasuredHeight() - rwbVar.n());
                                if (z3) {
                                    if (y < rwbVar.o() + ((View) rwbVar.F.getParent()).getTop() && (rwbVar.Z || rwbVar.W.getTop() < rwbVar.o())) {
                                        z = true;
                                        if (!z4 || z) {
                                            if (!rwbVar.N) {
                                                rwbVar.N = true;
                                                bm.f3(cwbVar);
                                            }
                                            rwbVar.O = z4;
                                            if (z4) {
                                                f = -rwbVar.W.getTop();
                                                f2 = rwbVar.g;
                                            } else {
                                                f = rwbVar.F.getMeasuredHeight() - rwbVar.W.getTop();
                                                f2 = rwbVar.g;
                                            }
                                            i4 = (int) (f + f2);
                                        } else if (rwbVar.N) {
                                            rwbVar.N = false;
                                            bm.r(cwbVar);
                                        }
                                        j = rwbVar.j(i5, i4, rwbVar.a, rwbVar.b, rwbVar.W, false);
                                        if (j >= 0) {
                                            if (rwbVar.R) {
                                                if (!O) {
                                                    if (j < rwbVar.u) {
                                                        rwbVar.R = false;
                                                        rwbVar.j = true;
                                                        rwbVar.t();
                                                    } else if (j > rwbVar.v) {
                                                        rwbVar.R = false;
                                                        rwbVar.j = false;
                                                        rwbVar.t();
                                                    }
                                                }
                                            }
                                            if (rwbVar.j) {
                                                if (rwbVar.u != j && rwbVar.b(j)) {
                                                    CharSequence r = rwbVar.r(rwbVar.W, false);
                                                    rwbVar.h(j, nl2Var, false);
                                                    Layout layout = (Layout) nl2Var.d;
                                                    rwbVar.h(rwbVar.u, nl2Var, false);
                                                    Layout layout2 = (Layout) nl2Var.d;
                                                    if (layout != null && layout2 != null) {
                                                        int i6 = j;
                                                        while (true) {
                                                            int i7 = i6 - 1;
                                                            if (i7 < 0 || !rwb.x(r.charAt(i7))) {
                                                                break;
                                                            }
                                                            i6--;
                                                        }
                                                        int lineForOffset = layout2.getLineForOffset(i6);
                                                        int lineForOffset2 = layout2.getLineForOffset(rwbVar.u);
                                                        int lineForOffset3 = layout2.getLineForOffset(j);
                                                        if (O || layout != layout2 || (lineForOffset3 != layout2.getLineForOffset(rwbVar.u) && lineForOffset3 == lineForOffset)) {
                                                            rwbVar.z(j, i6, O, rwbVar.a0.b, f5, mwbVar);
                                                            bm.Z3(rwbVar.C);
                                                            rwbVar.v();
                                                        } else if (-1 == layout2.getParagraphDirection(layout2.getLineForOffset(j)) || layout2.isRtlCharAt(j) || lineForOffset != lineForOffset2 || lineForOffset3 != lineForOffset) {
                                                            rwbVar.u = j;
                                                            int i8 = rwbVar.v;
                                                            if (j > i8) {
                                                                rwbVar.v = j;
                                                                rwbVar.u = i8;
                                                                rwbVar.j = false;
                                                            }
                                                            bm.Z3(rwbVar.C);
                                                            rwbVar.v();
                                                        } else {
                                                            int i9 = j;
                                                            while (true) {
                                                                int i10 = i9 + 1;
                                                                if (i10 >= r.length() || !rwb.x(r.charAt(i10))) {
                                                                    break;
                                                                }
                                                                i9 = i10;
                                                            }
                                                            int abs = Math.abs(j - i6);
                                                            int abs2 = Math.abs(j - i9);
                                                            if (rwbVar.y) {
                                                                rwbVar.y = i >= 0;
                                                            }
                                                            int i11 = j - 1;
                                                            boolean z5 = i11 > 0 && rwb.x(r.charAt(i11));
                                                            if (j >= r.length()) {
                                                                j = r.length();
                                                                charAt = '\n';
                                                            } else {
                                                                charAt = r.charAt(j);
                                                            }
                                                            if (rwbVar.u >= r.length()) {
                                                                rwbVar.u = r.length();
                                                                charAt2 = '\n';
                                                            } else {
                                                                charAt2 = r.charAt(rwbVar.u);
                                                            }
                                                            int i12 = rwbVar.u;
                                                            if ((j < i12 && abs < abs2) || ((j > i12 && i < 0) || !rwb.x(charAt) || ((rwb.x(charAt2) && !rwbVar.y) || j == 0 || !z5 || charAt2 == '\n'))) {
                                                                if (!rwbVar.y || j != 1) {
                                                                    if (j >= rwbVar.u || !rwb.x(charAt) || ((rwb.x(charAt2) && !rwbVar.y) || charAt2 == '\n')) {
                                                                        rwbVar.u = j;
                                                                        i6 = j;
                                                                    } else {
                                                                        rwbVar.u = i6;
                                                                        rwbVar.y = true;
                                                                    }
                                                                    int i13 = rwbVar.v;
                                                                    if (i6 > i13) {
                                                                        rwbVar.v = i6;
                                                                        rwbVar.u = i13;
                                                                        rwbVar.j = false;
                                                                    }
                                                                    bm.Z3(rwbVar.C);
                                                                    rwbVar.v();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                rwbVar.E();
                                            } else {
                                                if (j != rwbVar.v && rwbVar.b(j)) {
                                                    CharSequence r2 = rwbVar.r(rwbVar.W, false);
                                                    int i14 = j;
                                                    while (i14 < r2.length() && rwb.x(r2.charAt(i14))) {
                                                        i14++;
                                                    }
                                                    rwbVar.h(j, nl2Var, false);
                                                    Layout layout3 = (Layout) nl2Var.d;
                                                    rwbVar.h(rwbVar.v, nl2Var, false);
                                                    Layout layout4 = (Layout) nl2Var.d;
                                                    if (layout3 != null && layout4 != null) {
                                                        if (j > r2.length()) {
                                                            j = r2.length();
                                                        }
                                                        int lineForOffset4 = layout4.getLineForOffset(i14);
                                                        int lineForOffset5 = layout4.getLineForOffset(rwbVar.v);
                                                        int lineForOffset6 = layout4.getLineForOffset(j);
                                                        if (O || layout3 != layout4 || (lineForOffset6 != layout4.getLineForOffset(rwbVar.v) && lineForOffset6 == lineForOffset4)) {
                                                            rwbVar.z(j, i14, O, rwbVar.a0.b, f5, mwbVar);
                                                            bm.Z3(rwbVar.C);
                                                            rwbVar.v();
                                                        } else if (-1 == layout4.getParagraphDirection(layout4.getLineForOffset(j)) || layout4.isRtlCharAt(j) || lineForOffset5 != lineForOffset4 || lineForOffset6 != lineForOffset4) {
                                                            rwbVar.v = j;
                                                            int i15 = rwbVar.u;
                                                            if (i15 > j) {
                                                                rwbVar.v = i15;
                                                                rwbVar.u = j;
                                                                rwbVar.j = true;
                                                            }
                                                            bm.Z3(rwbVar.C);
                                                            rwbVar.v();
                                                        } else {
                                                            int i16 = j;
                                                            while (true) {
                                                                int i17 = i16 - 1;
                                                                if (i17 < 0 || !rwb.x(r2.charAt(i17))) {
                                                                    break;
                                                                }
                                                                i16--;
                                                            }
                                                            int abs3 = Math.abs(j - i14);
                                                            int abs4 = Math.abs(j - i16);
                                                            int i18 = j - 1;
                                                            boolean z6 = i18 > 0 && rwb.x(r2.charAt(i18));
                                                            if (rwbVar.y) {
                                                                rwbVar.y = i <= 0;
                                                            }
                                                            int i19 = rwbVar.v;
                                                            if (i19 > 0 && rwb.x(r2.charAt(i19 - 1))) {
                                                                z2 = true;
                                                            }
                                                            int i20 = rwbVar.v;
                                                            if ((j > i20 && abs3 <= abs4) || ((j < i20 && i > 0) || !z6 || (z2 && !rwbVar.y))) {
                                                                if (j <= i20 || !z6 || (z2 && !rwbVar.y)) {
                                                                    rwbVar.v = j;
                                                                    i14 = j;
                                                                } else {
                                                                    rwbVar.v = i14;
                                                                    rwbVar.y = true;
                                                                }
                                                                int i21 = rwbVar.u;
                                                                if (i21 > i14) {
                                                                    rwbVar.v = i21;
                                                                    rwbVar.u = i14;
                                                                    rwbVar.j = true;
                                                                }
                                                                bm.Z3(rwbVar.C);
                                                                rwbVar.v();
                                                            }
                                                        }
                                                    }
                                                }
                                                rwbVar.E();
                                            }
                                        }
                                        rwbVar.T(rwbVar.b0);
                                    }
                                }
                                z = false;
                                if (z4) {
                                }
                                if (!rwbVar.N) {
                                }
                                rwbVar.O = z4;
                                if (z4) {
                                }
                                i4 = (int) (f + f2);
                                j = rwbVar.j(i5, i4, rwbVar.a, rwbVar.b, rwbVar.W, false);
                                if (j >= 0) {
                                }
                                rwbVar.T(rwbVar.b0);
                            }
                        }
                        return true;
                    }
                }
                return rwbVar.i;
            }
            rwbVar.u();
            if (rwbVar.i && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            rwbVar.i = false;
            rwbVar.R = false;
            rwbVar.k = false;
            if (rwbVar.w()) {
                rwbVar.C.invalidate();
                bm.r(cubVar);
                bm.f3(cubVar);
                rwbVar.S();
            }
            if (rwbVar.N) {
                rwbVar.N = false;
                bm.r(cwbVar);
            }
            return rwbVar.i;
        }
        return false;
    }
}
