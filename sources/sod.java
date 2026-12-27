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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sod extends View {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    Path e;
    public final ArrayList f;
    public float h;
    public float n;
    public final /* synthetic */ tod r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sod(tod todVar, Context context) {
        super(context);
        this.r = todVar;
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
        tod todVar = this.r;
        if (todVar.w() && !todVar.i) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
                this.d = System.currentTimeMillis();
            } else if (action == 1 && System.currentTimeMillis() - this.d < 200 && izg.b((int) this.b, (int) this.c, (int) motionEvent.getX(), (int) motionEvent.getY()) < todVar.m) {
                todVar.J(motionEvent.getRawX(), motionEvent.getRawY());
                todVar.t();
                todVar.e(false);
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
        tod todVar = this.r;
        if (!todVar.i0 || (viewGroup = todVar.F) == null) {
            return;
        }
        viewGroup.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [android.view.View, sod] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ptb ptbVar;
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
        tod todVar = this.r;
        ptb ptbVar2 = todVar.m0;
        OvershootInterpolator overshootInterpolator = todVar.c0;
        RectF rectF = todVar.S;
        RectF rectF2 = todVar.T;
        kn2 kn2Var = todVar.a0;
        if (todVar.w()) {
            int M = an.M(22.0f);
            int i3 = todVar.x;
            todVar.M();
            ood oodVar = todVar.W;
            Paint paint = this.a;
            if (oodVar != null) {
                canvas.save();
                int[] k = todVar.k();
                f = 2.0f;
                float f3 = k[1] + todVar.b;
                c = 1;
                float f4 = k[0] + todVar.a;
                canvas.translate(f4, f3);
                ood oodVar2 = todVar.W;
                f2 = 8.0f;
                hh7 messageObject = oodVar2 instanceof vf2 ? ((vf2) oodVar2).getMessageObject() : null;
                if (messageObject == null || !messageObject.a4()) {
                    paint.setColor(todVar.s(fqd.gg));
                } else {
                    paint.setColor(todVar.s(fqd.Hc));
                }
                int length = todVar.r(todVar.W, false).length();
                int i4 = todVar.v;
                if (i4 >= 0 && i4 <= length) {
                    todVar.h(i4, kn2Var, false);
                    Layout layout = (Layout) kn2Var.d;
                    if (layout != null) {
                        boolean z3 = false;
                        int i5 = todVar.v - kn2Var.a;
                        int length2 = layout.getText().length();
                        if (i5 > length2) {
                            i5 = length2;
                        }
                        int lineForOffset = layout.getLineForOffset(i5);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i5);
                        ptbVar = ptbVar2;
                        int lineBottom = (int) (layout.getLineBottom(lineForOffset) + kn2Var.b);
                        float f5 = primaryHorizontal + kn2Var.c;
                        Rect rect = (Rect) kn2Var.e;
                        if (rect != null) {
                            f5 = rect.right - todVar.a;
                            lineBottom = rect.bottom - todVar.b;
                            isRtlCharAt2 = false;
                        } else {
                            isRtlCharAt2 = layout.isRtlCharAt(todVar.v);
                        }
                        float f6 = lineBottom;
                        float f7 = f3 + f6;
                        if (f7 <= todVar.d0 + i3 || f7 >= todVar.F.getMeasuredHeight()) {
                            i = i3;
                            rectF2.setEmpty();
                            z = z3;
                        } else if (isRtlCharAt2) {
                            i = i3;
                            canvas.save();
                            float f8 = M;
                            canvas.translate(f5 - f8, f6);
                            float interpolation = overshootInterpolator.getInterpolation(todVar.V);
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
                            float interpolation2 = overshootInterpolator.getInterpolation(todVar.V);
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
                ptbVar = ptbVar2;
                i = i3;
                z = false;
                i2 = z ? 1 : 0;
                z2 = z;
                canvas.restore();
                r19 = z2;
            } else {
                ptbVar = ptbVar2;
                i = i3;
                c = 1;
                r19 = 0;
                f = 2.0f;
                f2 = 8.0f;
                i2 = 0;
            }
            todVar.N();
            if (todVar.W != null) {
                canvas.save();
                int[] k2 = todVar.k();
                float f14 = k2[c] + todVar.b;
                float f15 = k2[r19] + todVar.a;
                canvas.translate(f15, f14);
                boolean z4 = r19;
                int length3 = todVar.r(todVar.W, z4).length();
                int i6 = todVar.u;
                if (i6 >= 0 && i6 <= length3) {
                    todVar.h(i6, kn2Var, z4);
                    Layout layout2 = (Layout) kn2Var.d;
                    if (layout2 != null) {
                        int i7 = todVar.u - kn2Var.a;
                        int lineForOffset2 = layout2.getLineForOffset(i7);
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(i7);
                        int lineBottom2 = (int) (layout2.getLineBottom(lineForOffset2) + kn2Var.b);
                        float f16 = primaryHorizontal2 + kn2Var.c;
                        Rect rect2 = (Rect) kn2Var.e;
                        if (rect2 != null) {
                            f16 = rect2.left - todVar.a;
                            lineBottom2 = rect2.bottom - todVar.b;
                            isRtlCharAt = false;
                        } else {
                            isRtlCharAt = layout2.isRtlCharAt(todVar.u);
                        }
                        float f17 = lineBottom2;
                        float f18 = f14 + f17;
                        if (f18 <= i + todVar.d0 || f18 >= todVar.F.getMeasuredHeight()) {
                            if (f18 > 0.0f && f18 - todVar.l() < todVar.F.getMeasuredHeight()) {
                                i2++;
                            }
                            rectF.setEmpty();
                        } else if (isRtlCharAt) {
                            canvas.save();
                            canvas.translate(f16, f17);
                            float interpolation3 = overshootInterpolator.getInterpolation(todVar.V);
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
                            float interpolation4 = overshootInterpolator.getInterpolation(todVar.V);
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
            if (i2 != 0 && todVar.i) {
                if (!todVar.j) {
                    todVar.M();
                }
                todVar.T(todVar.b0);
                if (todVar.I != todVar.H || todVar.L != todVar.K) {
                    invalidate();
                }
            }
            if (!todVar.Q) {
                an.r(ptbVar);
                an.h3(ptbVar);
            }
            qt4 qt4Var = todVar.Y;
            if (qt4Var != null) {
                qt4Var.invalidateContentRect();
                qt4 qt4Var2 = todVar.Y;
                if (qt4Var2 != null) {
                    qt4Var2.c();
                }
            }
            if (todVar.k) {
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
        tod todVar = this.r;
        ptb ptbVar = todVar.m0;
        eod eodVar = todVar.e0;
        kn2 kn2Var = todVar.a0;
        boolean z2 = false;
        if (todVar.w()) {
            if (motionEvent.getPointerCount() > 1) {
                return todVar.i;
            }
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int i = todVar.b0 - x;
            todVar.b0 = x;
            int action = motionEvent.getAction();
            if (action == 0) {
                if (!todVar.i) {
                    float f3 = x;
                    float f4 = y;
                    if (todVar.S.contains(f3, f4)) {
                        todVar.N();
                        if (todVar.W != null) {
                            todVar.i = true;
                            todVar.j = true;
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A = todVar.A(todVar.u);
                            float l = todVar.l() / 2;
                            int[] k = todVar.k();
                            if (todVar.h0) {
                                todVar.f = ((A[0] + todVar.a) + k[0]) - x;
                            } else {
                                todVar.f = 0.0f;
                            }
                            todVar.g = (((A[1] + todVar.b) + k[1]) - y) - l;
                            todVar.t();
                            todVar.C.invalidate();
                            return true;
                        }
                    } else {
                        if (!todVar.T.contains(f3, f4)) {
                            todVar.i = false;
                            todVar.e = true;
                            return todVar.i;
                        }
                        todVar.M();
                        if (todVar.W != null) {
                            todVar.i = true;
                            todVar.j = false;
                            ViewParent parent3 = getParent();
                            if (parent3 != null) {
                                parent3.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A2 = todVar.A(todVar.v);
                            float l2 = todVar.l() / 2;
                            int[] k2 = todVar.k();
                            todVar.f = ((A2[0] + todVar.a) + k2[0]) - x;
                            todVar.g = (((A2[1] + todVar.b) + k2[1]) - y) - l2;
                            todVar.T(todVar.b0);
                            todVar.t();
                            todVar.C.invalidate();
                            return true;
                        }
                    }
                }
                return true;
            }
            if (action != 1) {
                if (action == 2) {
                    if (todVar.i) {
                        if (todVar.j) {
                            todVar.N();
                        } else {
                            todVar.M();
                        }
                        if (todVar.W == null) {
                            return todVar.i;
                        }
                        int i2 = (int) (x + todVar.f);
                        int i3 = (int) (y + todVar.g);
                        boolean O = todVar.O(i2, i3);
                        if (todVar.W != null) {
                            if (todVar.j) {
                                todVar.h(todVar.u, kn2Var, false);
                            } else {
                                todVar.h(todVar.v, kn2Var, false);
                            }
                            if (((Layout) kn2Var.d) != null) {
                                float f5 = kn2Var.b;
                                ood oodVar = todVar.W;
                                int[] k3 = todVar.k();
                                int i4 = i3 - k3[1];
                                int i5 = i2 - k3[0];
                                boolean z3 = todVar.E != null;
                                boolean z4 = z3 && y - todVar.m > todVar.F.getMeasuredHeight() - todVar.n() && (todVar.j0 || todVar.Z || todVar.W.getBottom() > todVar.F.getMeasuredHeight() - todVar.n());
                                if (z3) {
                                    if (y < todVar.o() + ((View) todVar.F.getParent()).getTop() && (todVar.Z || todVar.W.getTop() < todVar.o())) {
                                        z = true;
                                        if (!z4 || z) {
                                            if (!todVar.N) {
                                                todVar.N = true;
                                                an.h3(eodVar);
                                            }
                                            todVar.O = z4;
                                            if (z4) {
                                                f = -todVar.W.getTop();
                                                f2 = todVar.g;
                                            } else {
                                                f = todVar.F.getMeasuredHeight() - todVar.W.getTop();
                                                f2 = todVar.g;
                                            }
                                            i4 = (int) (f + f2);
                                        } else if (todVar.N) {
                                            todVar.N = false;
                                            an.r(eodVar);
                                        }
                                        j = todVar.j(i5, i4, todVar.a, todVar.b, todVar.W, false);
                                        if (j >= 0) {
                                            if (todVar.R) {
                                                if (!O) {
                                                    if (j < todVar.u) {
                                                        todVar.R = false;
                                                        todVar.j = true;
                                                        todVar.t();
                                                    } else if (j > todVar.v) {
                                                        todVar.R = false;
                                                        todVar.j = false;
                                                        todVar.t();
                                                    }
                                                }
                                            }
                                            if (todVar.j) {
                                                if (todVar.u != j && todVar.b(j)) {
                                                    CharSequence r = todVar.r(todVar.W, false);
                                                    todVar.h(j, kn2Var, false);
                                                    Layout layout = (Layout) kn2Var.d;
                                                    todVar.h(todVar.u, kn2Var, false);
                                                    Layout layout2 = (Layout) kn2Var.d;
                                                    if (layout != null && layout2 != null) {
                                                        int i6 = j;
                                                        while (true) {
                                                            int i7 = i6 - 1;
                                                            if (i7 < 0 || !tod.x(r.charAt(i7))) {
                                                                break;
                                                            }
                                                            i6--;
                                                        }
                                                        int lineForOffset = layout2.getLineForOffset(i6);
                                                        int lineForOffset2 = layout2.getLineForOffset(todVar.u);
                                                        int lineForOffset3 = layout2.getLineForOffset(j);
                                                        if (O || layout != layout2 || (lineForOffset3 != layout2.getLineForOffset(todVar.u) && lineForOffset3 == lineForOffset)) {
                                                            todVar.z(j, i6, O, todVar.a0.b, f5, oodVar);
                                                            an.c4(todVar.C);
                                                            todVar.v();
                                                        } else if (-1 == layout2.getParagraphDirection(layout2.getLineForOffset(j)) || layout2.isRtlCharAt(j) || lineForOffset != lineForOffset2 || lineForOffset3 != lineForOffset) {
                                                            todVar.u = j;
                                                            int i8 = todVar.v;
                                                            if (j > i8) {
                                                                todVar.v = j;
                                                                todVar.u = i8;
                                                                todVar.j = false;
                                                            }
                                                            an.c4(todVar.C);
                                                            todVar.v();
                                                        } else {
                                                            int i9 = j;
                                                            while (true) {
                                                                int i10 = i9 + 1;
                                                                if (i10 >= r.length() || !tod.x(r.charAt(i10))) {
                                                                    break;
                                                                }
                                                                i9 = i10;
                                                            }
                                                            int abs = Math.abs(j - i6);
                                                            int abs2 = Math.abs(j - i9);
                                                            if (todVar.y) {
                                                                todVar.y = i >= 0;
                                                            }
                                                            int i11 = j - 1;
                                                            boolean z5 = i11 > 0 && tod.x(r.charAt(i11));
                                                            if (j >= r.length()) {
                                                                j = r.length();
                                                                charAt = '\n';
                                                            } else {
                                                                charAt = r.charAt(j);
                                                            }
                                                            if (todVar.u >= r.length()) {
                                                                todVar.u = r.length();
                                                                charAt2 = '\n';
                                                            } else {
                                                                charAt2 = r.charAt(todVar.u);
                                                            }
                                                            int i12 = todVar.u;
                                                            if ((j < i12 && abs < abs2) || ((j > i12 && i < 0) || !tod.x(charAt) || ((tod.x(charAt2) && !todVar.y) || j == 0 || !z5 || charAt2 == '\n'))) {
                                                                if (!todVar.y || j != 1) {
                                                                    if (j >= todVar.u || !tod.x(charAt) || ((tod.x(charAt2) && !todVar.y) || charAt2 == '\n')) {
                                                                        todVar.u = j;
                                                                        i6 = j;
                                                                    } else {
                                                                        todVar.u = i6;
                                                                        todVar.y = true;
                                                                    }
                                                                    int i13 = todVar.v;
                                                                    if (i6 > i13) {
                                                                        todVar.v = i6;
                                                                        todVar.u = i13;
                                                                        todVar.j = false;
                                                                    }
                                                                    an.c4(todVar.C);
                                                                    todVar.v();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                todVar.E();
                                            } else {
                                                if (j != todVar.v && todVar.b(j)) {
                                                    CharSequence r2 = todVar.r(todVar.W, false);
                                                    int i14 = j;
                                                    while (i14 < r2.length() && tod.x(r2.charAt(i14))) {
                                                        i14++;
                                                    }
                                                    todVar.h(j, kn2Var, false);
                                                    Layout layout3 = (Layout) kn2Var.d;
                                                    todVar.h(todVar.v, kn2Var, false);
                                                    Layout layout4 = (Layout) kn2Var.d;
                                                    if (layout3 != null && layout4 != null) {
                                                        if (j > r2.length()) {
                                                            j = r2.length();
                                                        }
                                                        int lineForOffset4 = layout4.getLineForOffset(i14);
                                                        int lineForOffset5 = layout4.getLineForOffset(todVar.v);
                                                        int lineForOffset6 = layout4.getLineForOffset(j);
                                                        if (O || layout3 != layout4 || (lineForOffset6 != layout4.getLineForOffset(todVar.v) && lineForOffset6 == lineForOffset4)) {
                                                            todVar.z(j, i14, O, todVar.a0.b, f5, oodVar);
                                                            an.c4(todVar.C);
                                                            todVar.v();
                                                        } else if (-1 == layout4.getParagraphDirection(layout4.getLineForOffset(j)) || layout4.isRtlCharAt(j) || lineForOffset5 != lineForOffset4 || lineForOffset6 != lineForOffset4) {
                                                            todVar.v = j;
                                                            int i15 = todVar.u;
                                                            if (i15 > j) {
                                                                todVar.v = i15;
                                                                todVar.u = j;
                                                                todVar.j = true;
                                                            }
                                                            an.c4(todVar.C);
                                                            todVar.v();
                                                        } else {
                                                            int i16 = j;
                                                            while (true) {
                                                                int i17 = i16 - 1;
                                                                if (i17 < 0 || !tod.x(r2.charAt(i17))) {
                                                                    break;
                                                                }
                                                                i16--;
                                                            }
                                                            int abs3 = Math.abs(j - i14);
                                                            int abs4 = Math.abs(j - i16);
                                                            int i18 = j - 1;
                                                            boolean z6 = i18 > 0 && tod.x(r2.charAt(i18));
                                                            if (todVar.y) {
                                                                todVar.y = i <= 0;
                                                            }
                                                            int i19 = todVar.v;
                                                            if (i19 > 0 && tod.x(r2.charAt(i19 - 1))) {
                                                                z2 = true;
                                                            }
                                                            int i20 = todVar.v;
                                                            if ((j > i20 && abs3 <= abs4) || ((j < i20 && i > 0) || !z6 || (z2 && !todVar.y))) {
                                                                if (j <= i20 || !z6 || (z2 && !todVar.y)) {
                                                                    todVar.v = j;
                                                                    i14 = j;
                                                                } else {
                                                                    todVar.v = i14;
                                                                    todVar.y = true;
                                                                }
                                                                int i21 = todVar.u;
                                                                if (i21 > i14) {
                                                                    todVar.v = i21;
                                                                    todVar.u = i14;
                                                                    todVar.j = true;
                                                                }
                                                                an.c4(todVar.C);
                                                                todVar.v();
                                                            }
                                                        }
                                                    }
                                                }
                                                todVar.E();
                                            }
                                        }
                                        todVar.T(todVar.b0);
                                    }
                                }
                                z = false;
                                if (z4) {
                                }
                                if (!todVar.N) {
                                }
                                todVar.O = z4;
                                if (z4) {
                                }
                                i4 = (int) (f + f2);
                                j = todVar.j(i5, i4, todVar.a, todVar.b, todVar.W, false);
                                if (j >= 0) {
                                }
                                todVar.T(todVar.b0);
                            }
                        }
                        return true;
                    }
                }
                return todVar.i;
            }
            todVar.u();
            if (todVar.i && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            todVar.i = false;
            todVar.R = false;
            todVar.k = false;
            if (todVar.w()) {
                todVar.C.invalidate();
                an.r(ptbVar);
                an.h3(ptbVar);
                todVar.S();
            }
            if (todVar.N) {
                todVar.N = false;
                an.r(eodVar);
            }
            return todVar.i;
        }
        return false;
    }
}
