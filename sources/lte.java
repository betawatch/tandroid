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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lte extends View {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    Path e;
    public final ArrayList f;
    public float h;
    public float n;
    public final /* synthetic */ mte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lte(mte mteVar, Context context) {
        super(context);
        this.r = mteVar;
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
        mte mteVar = this.r;
        if (mteVar.w() && !mteVar.i) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
                this.d = System.currentTimeMillis();
            } else if (action == 1 && System.currentTimeMillis() - this.d < 200 && n3i.b((int) this.b, (int) this.c, (int) motionEvent.getX(), (int) motionEvent.getY()) < mteVar.m) {
                mteVar.J(motionEvent.getRawX(), motionEvent.getRawY());
                mteVar.t();
                mteVar.e(false);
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
        mte mteVar = this.r;
        if (!mteVar.i0 || (viewGroup = mteVar.F) == null) {
            return;
        }
        viewGroup.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [android.view.View, lte] */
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
        mte mteVar = this.r;
        ocb ocbVar2 = mteVar.m0;
        OvershootInterpolator overshootInterpolator = mteVar.c0;
        RectF rectF = mteVar.S;
        RectF rectF2 = mteVar.T;
        kj2 kj2Var = mteVar.a0;
        if (mteVar.w()) {
            int M = pm.M(22.0f);
            int i3 = mteVar.x;
            mteVar.M();
            hte hteVar = mteVar.W;
            Paint paint = this.a;
            if (hteVar != null) {
                canvas.save();
                int[] k = mteVar.k();
                f = 2.0f;
                float f3 = k[1] + mteVar.b;
                c = 1;
                float f4 = k[0] + mteVar.a;
                canvas.translate(f4, f3);
                hte hteVar2 = mteVar.W;
                f2 = 8.0f;
                z77 messageObject = hteVar2 instanceof hc2 ? ((hc2) hteVar2).getMessageObject() : null;
                if (messageObject == null || !messageObject.c4()) {
                    paint.setColor(mteVar.s(ave.gg));
                } else {
                    paint.setColor(mteVar.s(ave.Hc));
                }
                int length = mteVar.r(mteVar.W, false).length();
                int i4 = mteVar.v;
                if (i4 >= 0 && i4 <= length) {
                    mteVar.h(i4, kj2Var, false);
                    Layout layout = (Layout) kj2Var.d;
                    if (layout != null) {
                        boolean z3 = false;
                        int i5 = mteVar.v - kj2Var.a;
                        int length2 = layout.getText().length();
                        if (i5 > length2) {
                            i5 = length2;
                        }
                        int lineForOffset = layout.getLineForOffset(i5);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i5);
                        ocbVar = ocbVar2;
                        int lineBottom = (int) (layout.getLineBottom(lineForOffset) + kj2Var.b);
                        float f5 = primaryHorizontal + kj2Var.c;
                        Rect rect = (Rect) kj2Var.e;
                        if (rect != null) {
                            f5 = rect.right - mteVar.a;
                            lineBottom = rect.bottom - mteVar.b;
                            isRtlCharAt2 = false;
                        } else {
                            isRtlCharAt2 = layout.isRtlCharAt(mteVar.v);
                        }
                        float f6 = lineBottom;
                        float f7 = f3 + f6;
                        if (f7 <= mteVar.d0 + i3 || f7 >= mteVar.F.getMeasuredHeight()) {
                            i = i3;
                            rectF2.setEmpty();
                            z = z3;
                        } else if (isRtlCharAt2) {
                            i = i3;
                            canvas.save();
                            float f8 = M;
                            canvas.translate(f5 - f8, f6);
                            float interpolation = overshootInterpolator.getInterpolation(mteVar.V);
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
                            float interpolation2 = overshootInterpolator.getInterpolation(mteVar.V);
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
            mteVar.N();
            if (mteVar.W != null) {
                canvas.save();
                int[] k2 = mteVar.k();
                float f14 = k2[c] + mteVar.b;
                float f15 = k2[r19] + mteVar.a;
                canvas.translate(f15, f14);
                boolean z4 = r19;
                int length3 = mteVar.r(mteVar.W, z4).length();
                int i6 = mteVar.u;
                if (i6 >= 0 && i6 <= length3) {
                    mteVar.h(i6, kj2Var, z4);
                    Layout layout2 = (Layout) kj2Var.d;
                    if (layout2 != null) {
                        int i7 = mteVar.u - kj2Var.a;
                        int lineForOffset2 = layout2.getLineForOffset(i7);
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(i7);
                        int lineBottom2 = (int) (layout2.getLineBottom(lineForOffset2) + kj2Var.b);
                        float f16 = primaryHorizontal2 + kj2Var.c;
                        Rect rect2 = (Rect) kj2Var.e;
                        if (rect2 != null) {
                            f16 = rect2.left - mteVar.a;
                            lineBottom2 = rect2.bottom - mteVar.b;
                            isRtlCharAt = false;
                        } else {
                            isRtlCharAt = layout2.isRtlCharAt(mteVar.u);
                        }
                        float f17 = lineBottom2;
                        float f18 = f14 + f17;
                        if (f18 <= i + mteVar.d0 || f18 >= mteVar.F.getMeasuredHeight()) {
                            if (f18 > 0.0f && f18 - mteVar.l() < mteVar.F.getMeasuredHeight()) {
                                i2++;
                            }
                            rectF.setEmpty();
                        } else if (isRtlCharAt) {
                            canvas.save();
                            canvas.translate(f16, f17);
                            float interpolation3 = overshootInterpolator.getInterpolation(mteVar.V);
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
                            float interpolation4 = overshootInterpolator.getInterpolation(mteVar.V);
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
            if (i2 != 0 && mteVar.i) {
                if (!mteVar.j) {
                    mteVar.M();
                }
                mteVar.T(mteVar.b0);
                if (mteVar.I != mteVar.H || mteVar.L != mteVar.K) {
                    invalidate();
                }
            }
            if (!mteVar.Q) {
                pm.r(ocbVar);
                pm.h3(ocbVar);
            }
            in4 in4Var = mteVar.Y;
            if (in4Var != null) {
                in4Var.invalidateContentRect();
                in4 in4Var2 = mteVar.Y;
                if (in4Var2 != null) {
                    in4Var2.c();
                }
            }
            if (mteVar.k) {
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
        mte mteVar = this.r;
        ocb ocbVar = mteVar.m0;
        xse xseVar = mteVar.e0;
        kj2 kj2Var = mteVar.a0;
        boolean z2 = false;
        if (mteVar.w()) {
            if (motionEvent.getPointerCount() > 1) {
                return mteVar.i;
            }
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int i = mteVar.b0 - x;
            mteVar.b0 = x;
            int action = motionEvent.getAction();
            if (action == 0) {
                if (!mteVar.i) {
                    float f3 = x;
                    float f4 = y;
                    if (mteVar.S.contains(f3, f4)) {
                        mteVar.N();
                        if (mteVar.W != null) {
                            mteVar.i = true;
                            mteVar.j = true;
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A = mteVar.A(mteVar.u);
                            float l = mteVar.l() / 2;
                            int[] k = mteVar.k();
                            if (mteVar.h0) {
                                mteVar.f = ((A[0] + mteVar.a) + k[0]) - x;
                            } else {
                                mteVar.f = 0.0f;
                            }
                            mteVar.g = (((A[1] + mteVar.b) + k[1]) - y) - l;
                            mteVar.t();
                            mteVar.C.invalidate();
                            return true;
                        }
                    } else {
                        if (!mteVar.T.contains(f3, f4)) {
                            mteVar.i = false;
                            mteVar.e = true;
                            return mteVar.i;
                        }
                        mteVar.M();
                        if (mteVar.W != null) {
                            mteVar.i = true;
                            mteVar.j = false;
                            ViewParent parent3 = getParent();
                            if (parent3 != null) {
                                parent3.requestDisallowInterceptTouchEvent(true);
                            }
                            int[] A2 = mteVar.A(mteVar.v);
                            float l2 = mteVar.l() / 2;
                            int[] k2 = mteVar.k();
                            mteVar.f = ((A2[0] + mteVar.a) + k2[0]) - x;
                            mteVar.g = (((A2[1] + mteVar.b) + k2[1]) - y) - l2;
                            mteVar.T(mteVar.b0);
                            mteVar.t();
                            mteVar.C.invalidate();
                            return true;
                        }
                    }
                }
                return true;
            }
            if (action != 1) {
                if (action == 2) {
                    if (mteVar.i) {
                        if (mteVar.j) {
                            mteVar.N();
                        } else {
                            mteVar.M();
                        }
                        if (mteVar.W == null) {
                            return mteVar.i;
                        }
                        int i2 = (int) (x + mteVar.f);
                        int i3 = (int) (y + mteVar.g);
                        boolean O = mteVar.O(i2, i3);
                        if (mteVar.W != null) {
                            if (mteVar.j) {
                                mteVar.h(mteVar.u, kj2Var, false);
                            } else {
                                mteVar.h(mteVar.v, kj2Var, false);
                            }
                            if (((Layout) kj2Var.d) != null) {
                                float f5 = kj2Var.b;
                                hte hteVar = mteVar.W;
                                int[] k3 = mteVar.k();
                                int i4 = i3 - k3[1];
                                int i5 = i2 - k3[0];
                                boolean z3 = mteVar.E != null;
                                boolean z4 = z3 && y - mteVar.m > mteVar.F.getMeasuredHeight() - mteVar.n() && (mteVar.j0 || mteVar.Z || mteVar.W.getBottom() > mteVar.F.getMeasuredHeight() - mteVar.n());
                                if (z3) {
                                    if (y < mteVar.o() + ((View) mteVar.F.getParent()).getTop() && (mteVar.Z || mteVar.W.getTop() < mteVar.o())) {
                                        z = true;
                                        if (!z4 || z) {
                                            if (!mteVar.N) {
                                                mteVar.N = true;
                                                pm.h3(xseVar);
                                            }
                                            mteVar.O = z4;
                                            if (z4) {
                                                f = -mteVar.W.getTop();
                                                f2 = mteVar.g;
                                            } else {
                                                f = mteVar.F.getMeasuredHeight() - mteVar.W.getTop();
                                                f2 = mteVar.g;
                                            }
                                            i4 = (int) (f + f2);
                                        } else if (mteVar.N) {
                                            mteVar.N = false;
                                            pm.r(xseVar);
                                        }
                                        j = mteVar.j(i5, i4, mteVar.a, mteVar.b, mteVar.W, false);
                                        if (j >= 0) {
                                            if (mteVar.R) {
                                                if (!O) {
                                                    if (j < mteVar.u) {
                                                        mteVar.R = false;
                                                        mteVar.j = true;
                                                        mteVar.t();
                                                    } else if (j > mteVar.v) {
                                                        mteVar.R = false;
                                                        mteVar.j = false;
                                                        mteVar.t();
                                                    }
                                                }
                                            }
                                            if (mteVar.j) {
                                                if (mteVar.u != j && mteVar.b(j)) {
                                                    CharSequence r = mteVar.r(mteVar.W, false);
                                                    mteVar.h(j, kj2Var, false);
                                                    Layout layout = (Layout) kj2Var.d;
                                                    mteVar.h(mteVar.u, kj2Var, false);
                                                    Layout layout2 = (Layout) kj2Var.d;
                                                    if (layout != null && layout2 != null) {
                                                        int i6 = j;
                                                        while (true) {
                                                            int i7 = i6 - 1;
                                                            if (i7 < 0 || !mte.x(r.charAt(i7))) {
                                                                break;
                                                            }
                                                            i6--;
                                                        }
                                                        int lineForOffset = layout2.getLineForOffset(i6);
                                                        int lineForOffset2 = layout2.getLineForOffset(mteVar.u);
                                                        int lineForOffset3 = layout2.getLineForOffset(j);
                                                        if (O || layout != layout2 || (lineForOffset3 != layout2.getLineForOffset(mteVar.u) && lineForOffset3 == lineForOffset)) {
                                                            mteVar.z(j, i6, O, mteVar.a0.b, f5, hteVar);
                                                            pm.c4(mteVar.C);
                                                            mteVar.v();
                                                        } else if (-1 == layout2.getParagraphDirection(layout2.getLineForOffset(j)) || layout2.isRtlCharAt(j) || lineForOffset != lineForOffset2 || lineForOffset3 != lineForOffset) {
                                                            mteVar.u = j;
                                                            int i8 = mteVar.v;
                                                            if (j > i8) {
                                                                mteVar.v = j;
                                                                mteVar.u = i8;
                                                                mteVar.j = false;
                                                            }
                                                            pm.c4(mteVar.C);
                                                            mteVar.v();
                                                        } else {
                                                            int i9 = j;
                                                            while (true) {
                                                                int i10 = i9 + 1;
                                                                if (i10 >= r.length() || !mte.x(r.charAt(i10))) {
                                                                    break;
                                                                }
                                                                i9 = i10;
                                                            }
                                                            int abs = Math.abs(j - i6);
                                                            int abs2 = Math.abs(j - i9);
                                                            if (mteVar.y) {
                                                                mteVar.y = i >= 0;
                                                            }
                                                            int i11 = j - 1;
                                                            boolean z5 = i11 > 0 && mte.x(r.charAt(i11));
                                                            if (j >= r.length()) {
                                                                j = r.length();
                                                                charAt = '\n';
                                                            } else {
                                                                charAt = r.charAt(j);
                                                            }
                                                            if (mteVar.u >= r.length()) {
                                                                mteVar.u = r.length();
                                                                charAt2 = '\n';
                                                            } else {
                                                                charAt2 = r.charAt(mteVar.u);
                                                            }
                                                            int i12 = mteVar.u;
                                                            if ((j < i12 && abs < abs2) || ((j > i12 && i < 0) || !mte.x(charAt) || ((mte.x(charAt2) && !mteVar.y) || j == 0 || !z5 || charAt2 == '\n'))) {
                                                                if (!mteVar.y || j != 1) {
                                                                    if (j >= mteVar.u || !mte.x(charAt) || ((mte.x(charAt2) && !mteVar.y) || charAt2 == '\n')) {
                                                                        mteVar.u = j;
                                                                        i6 = j;
                                                                    } else {
                                                                        mteVar.u = i6;
                                                                        mteVar.y = true;
                                                                    }
                                                                    int i13 = mteVar.v;
                                                                    if (i6 > i13) {
                                                                        mteVar.v = i6;
                                                                        mteVar.u = i13;
                                                                        mteVar.j = false;
                                                                    }
                                                                    pm.c4(mteVar.C);
                                                                    mteVar.v();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                mteVar.E();
                                            } else {
                                                if (j != mteVar.v && mteVar.b(j)) {
                                                    CharSequence r2 = mteVar.r(mteVar.W, false);
                                                    int i14 = j;
                                                    while (i14 < r2.length() && mte.x(r2.charAt(i14))) {
                                                        i14++;
                                                    }
                                                    mteVar.h(j, kj2Var, false);
                                                    Layout layout3 = (Layout) kj2Var.d;
                                                    mteVar.h(mteVar.v, kj2Var, false);
                                                    Layout layout4 = (Layout) kj2Var.d;
                                                    if (layout3 != null && layout4 != null) {
                                                        if (j > r2.length()) {
                                                            j = r2.length();
                                                        }
                                                        int lineForOffset4 = layout4.getLineForOffset(i14);
                                                        int lineForOffset5 = layout4.getLineForOffset(mteVar.v);
                                                        int lineForOffset6 = layout4.getLineForOffset(j);
                                                        if (O || layout3 != layout4 || (lineForOffset6 != layout4.getLineForOffset(mteVar.v) && lineForOffset6 == lineForOffset4)) {
                                                            mteVar.z(j, i14, O, mteVar.a0.b, f5, hteVar);
                                                            pm.c4(mteVar.C);
                                                            mteVar.v();
                                                        } else if (-1 == layout4.getParagraphDirection(layout4.getLineForOffset(j)) || layout4.isRtlCharAt(j) || lineForOffset5 != lineForOffset4 || lineForOffset6 != lineForOffset4) {
                                                            mteVar.v = j;
                                                            int i15 = mteVar.u;
                                                            if (i15 > j) {
                                                                mteVar.v = i15;
                                                                mteVar.u = j;
                                                                mteVar.j = true;
                                                            }
                                                            pm.c4(mteVar.C);
                                                            mteVar.v();
                                                        } else {
                                                            int i16 = j;
                                                            while (true) {
                                                                int i17 = i16 - 1;
                                                                if (i17 < 0 || !mte.x(r2.charAt(i17))) {
                                                                    break;
                                                                }
                                                                i16--;
                                                            }
                                                            int abs3 = Math.abs(j - i14);
                                                            int abs4 = Math.abs(j - i16);
                                                            int i18 = j - 1;
                                                            boolean z6 = i18 > 0 && mte.x(r2.charAt(i18));
                                                            if (mteVar.y) {
                                                                mteVar.y = i <= 0;
                                                            }
                                                            int i19 = mteVar.v;
                                                            if (i19 > 0 && mte.x(r2.charAt(i19 - 1))) {
                                                                z2 = true;
                                                            }
                                                            int i20 = mteVar.v;
                                                            if ((j > i20 && abs3 <= abs4) || ((j < i20 && i > 0) || !z6 || (z2 && !mteVar.y))) {
                                                                if (j <= i20 || !z6 || (z2 && !mteVar.y)) {
                                                                    mteVar.v = j;
                                                                    i14 = j;
                                                                } else {
                                                                    mteVar.v = i14;
                                                                    mteVar.y = true;
                                                                }
                                                                int i21 = mteVar.u;
                                                                if (i21 > i14) {
                                                                    mteVar.v = i21;
                                                                    mteVar.u = i14;
                                                                    mteVar.j = true;
                                                                }
                                                                pm.c4(mteVar.C);
                                                                mteVar.v();
                                                            }
                                                        }
                                                    }
                                                }
                                                mteVar.E();
                                            }
                                        }
                                        mteVar.T(mteVar.b0);
                                    }
                                }
                                z = false;
                                if (z4) {
                                }
                                if (!mteVar.N) {
                                }
                                mteVar.O = z4;
                                if (z4) {
                                }
                                i4 = (int) (f + f2);
                                j = mteVar.j(i5, i4, mteVar.a, mteVar.b, mteVar.W, false);
                                if (j >= 0) {
                                }
                                mteVar.T(mteVar.b0);
                            }
                        }
                        return true;
                    }
                }
                return mteVar.i;
            }
            mteVar.u();
            if (mteVar.i && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            mteVar.i = false;
            mteVar.R = false;
            mteVar.k = false;
            if (mteVar.w()) {
                mteVar.C.invalidate();
                pm.r(ocbVar);
                pm.h3(ocbVar);
                mteVar.S();
            }
            if (mteVar.N) {
                mteVar.N = false;
                pm.r(xseVar);
            }
            return mteVar.i;
        }
        return false;
    }
}
