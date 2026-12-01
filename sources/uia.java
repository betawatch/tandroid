// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class uia extends vra {
    public boolean m0;
    public final RectF n0;
    public boolean o0;
    public int p0;
    public int q0;
    public int r0;
    public int s0;
    public int t0;
    public int u0;
    public final lm v0;
    public final /* synthetic */ ija w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uia(ija ijaVar, Context context) {
        super(context, null);
        this.w0 = ijaVar;
        this.m0 = false;
        this.n0 = new RectF();
        this.I = new tia(this, this);
        gl.B(ctb.v0(ctb.h5, ijaVar.H0));
        this.v0 = new lm(this, 0L, 350L, q53.h);
    }

    @Override // vra
    public final void J(Canvas canvas, ArrayList arrayList) {
        ija ijaVar = this.w0;
        iia iiaVar = ijaVar.x1;
        tb9 tb9Var = ijaVar.v1;
        iia iiaVar2 = ijaVar.w1;
        if (iiaVar2.getVisibility() == 0 && iiaVar2.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(iiaVar2.getX(), iiaVar2.getY());
            iiaVar2.draw(canvas);
            canvas.restore();
        }
        if (tb9Var.getVisibility() == 0 && tb9Var.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(tb9Var.getX(), tb9Var.getY());
            tb9Var.draw(canvas);
            canvas.restore();
        }
        if (iiaVar.getVisibility() != 0 || iiaVar.getAlpha() < 0.0f) {
            return;
        }
        canvas.save();
        canvas.translate(iiaVar.getX(), iiaVar.getY());
        iiaVar.draw(canvas);
        canvas.restore();
    }

    @Override // vra, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float paddingTop = getPaddingTop();
        ija ijaVar = this.w0;
        canvas.clipRect(0.0f, paddingTop + ijaVar.k2, getMeasuredWidth(), getMeasuredHeight() + ijaVar.k2 + gl.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ul0 ul0Var = this.w0.L2;
        if (!(view instanceof x34) || ul0Var == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        ul0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
        canvas.clipPath(ul0Var.m());
        ul0Var.draw(canvas);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // vra
    public final ysb getResourceProvider() {
        return this.w0.H0;
    }

    @Override // vra, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gb gbVar = this.I;
        gbVar.b = this;
        gbVar.c();
    }

    @Override // vra, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.d();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        ija ijaVar = this.w0;
        Drawable drawable = ijaVar.I1;
        FrameLayout frameLayout = ijaVar.s1;
        canvas.translate(0.0f, ijaVar.k2);
        int M = gl.M(6.0f) + (ijaVar.g2 - ijaVar.r0) + this.p0;
        int M2 = ((ijaVar.g2 - ijaVar.r0) - gl.M(13.0f)) + this.p0;
        ijaVar.O1 = M2;
        int M3 = gl.M(60.0f) + getMeasuredHeight();
        int i = ijaVar.r0;
        int i2 = M3 + i;
        if (ijaVar.V) {
            f = 0.0f;
        } else {
            int i3 = ijaVar.x2.b;
            M += i3;
            f = this.v0.d(this.o0 && M2 + i < i3);
            M2 = gl.V1(f, M2 + i3, -i);
        }
        drawable.setBounds(0, M2, getMeasuredWidth(), i2);
        drawable.draw(canvas);
        float f2 = ijaVar.r0 + M2 + ijaVar.k2;
        if (ijaVar.n1 != f2) {
            ijaVar.n1 = f2;
            ijaVar.h1.invalidate();
        }
        if (frameLayout != null) {
            if (M2 > ijaVar.x2.b || frameLayout.getChildCount() <= 0) {
                frameLayout.setTranslationY(Math.max(0, ((M2 + ijaVar.r0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            } else {
                frameLayout.setTranslationY(0.0f);
                h31 h31Var = h31.x;
                if (h31Var != null) {
                    l21 l21Var = h31Var.e;
                    if (l21Var != null) {
                        l21Var.setTop(true);
                    }
                    h31Var.b();
                }
            }
        }
        if (f < 1.0f) {
            int M4 = gl.M(36.0f);
            float measuredWidth = (getMeasuredWidth() - M4) / 2;
            float f3 = M;
            float measuredWidth2 = (getMeasuredWidth() + M4) / 2;
            float M5 = gl.M(4.0f) + M;
            RectF rectF = this.n0;
            rectF.set(measuredWidth, f3, measuredWidth2, M5);
            ctb.s0.setColor(ctb.v0(ctb.zj, ijaVar.H0));
            ctb.s0.setAlpha((int) ((1.0f - f) * r2.getAlpha()));
            canvas.drawRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), ctb.s0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        boolean z = gl.B(ctb.v0(ctb.h5, ijaVar.H0)) > 0.721f && 0.0f > ((float) ijaVar.x2.b) * 0.5f;
        if (z != ((systemUiVisibility & TLObject.FLAG_13) > 0)) {
            setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
        canvas.restore();
        this.q0 = this.p0;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.o0;
        ija ijaVar = this.w0;
        if (z) {
            if (motionEvent.getAction() == 0 && ijaVar.g2 != 0 && motionEvent.getY() < ijaVar.g2 - gl.M(30.0f)) {
                ijaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && motionEvent.getY() < this.p0 - gl.M(30.0f)) {
            ijaVar.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a7  */
    @Override // vra, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int measuredHeight;
        int measuredHeight2;
        int childCount = getChildCount();
        int Q = Q();
        ija ijaVar = this.w0;
        nia niaVar = ijaVar.j1;
        int max = (ijaVar.d || Q > gl.M(20.0f) || gl.E) ? 0 : Math.max(ijaVar.x2.d, niaVar.getEmojiPadding());
        setBottomClip(max);
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight3 = childAt.getMeasuredHeight();
                int i12 = layoutParams.gravity;
                if (i12 == -1) {
                    i12 = 51;
                }
                int i13 = i12 & nr7.w1;
                int i14 = i12 & 7;
                if (i14 == 1) {
                    i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i14 != 5) {
                    i7 = getPaddingLeft() + layoutParams.leftMargin;
                    if (i13 == 16) {
                        if (i13 == 48) {
                            i10 = this.p0 + getPaddingTop() + layoutParams.topMargin;
                        } else if (i13 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = of4.f(i4, max, i2, measuredHeight3);
                            i9 = layoutParams.bottomMargin;
                        }
                        if (niaVar != null && niaVar.n(childAt)) {
                            if (gl.P1()) {
                                measuredHeight = getMeasuredHeight() + Q;
                                measuredHeight2 = childAt.getMeasuredHeight();
                            } else {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            }
                            i10 = measuredHeight - measuredHeight2;
                        }
                        if (childAt == ijaVar.o1) {
                            i10 += ijaVar.x2.d;
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                    } else {
                        i8 = ((((i4 - max) - (this.p0 + i2)) - measuredHeight3) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (niaVar != null) {
                        if (gl.P1()) {
                        }
                        i10 = measuredHeight - measuredHeight2;
                    }
                    if (childAt == ijaVar.o1) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                } else {
                    i5 = (((i3 - i) - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = ijaVar.s0;
                }
                i7 = i5 - i6;
                if (i13 == 16) {
                }
                i10 = i8 - i9;
                if (niaVar != null) {
                }
                if (childAt == ijaVar.o1) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        R();
        ijaVar.O0();
        ijaVar.P0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        uia uiaVar = this;
        ija ijaVar = uiaVar.w0;
        iia iiaVar = ijaVar.x1;
        FrameLayout frameLayout = ijaVar.T1;
        iia iiaVar2 = ijaVar.w1;
        tb9 tb9Var = ijaVar.v1;
        int size = uiaVar.getLayoutParams().height > 0 ? uiaVar.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i4 = 0;
        ijaVar.y1.G = uiaVar.getLayoutParams().height <= 0;
        ijaVar.A1.G = uiaVar.getLayoutParams().height <= 0;
        if (!ijaVar.V) {
            uiaVar.m0 = true;
            int i5 = ijaVar.s0;
            uiaVar.setPadding(i5, ijaVar.x2.b, i5, 0);
            uiaVar.m0 = false;
        }
        int paddingTop = size - uiaVar.getPaddingTop();
        int y = mm9.y(103.0f, Math.max(2, (int) Math.ceil(Math.max(ijaVar.D1.b(), ijaVar.B1.b() - 1) / 4.0f)), gl.M(48.0f) + gl.M(103.0f)) + ijaVar.r0;
        if (tb9Var.getVisibility() != 8) {
            int y2 = mm9.y(103.0f, Math.max(2, (int) Math.ceil((ijaVar.C1.b() - 1) / 4.0f)), gl.M(48.0f) + gl.M(103.0f)) + ijaVar.r0;
            if (y2 > y) {
                y = gl.V1(tb9Var.getAlpha(), y, y2);
            }
        }
        int i6 = y < paddingTop ? 0 : paddingTop - ((paddingTop / 5) * 3);
        int M = gl.M((frameLayout != null ? 48 : 0) + 100) + ijaVar.x2.d;
        if (iiaVar2.getPaddingTop() != i6 || iiaVar2.getPaddingBottom() != M) {
            uiaVar.m0 = true;
            iiaVar2.setPadding(0, i6, 0, M);
            tb9Var.setPadding(0, i6, 0, M);
            uiaVar.m0 = false;
        }
        if (ijaVar.d && uiaVar.getLayoutParams().height <= 0 && iiaVar.getPaddingTop() != i6) {
            uiaVar.m0 = true;
            iiaVar.setPadding(0, 0, 0, gl.M((frameLayout == null ? 0 : 48) + 60) + ijaVar.x2.d);
            uiaVar.m0 = false;
        }
        boolean z = y >= size;
        uiaVar.o0 = z;
        uiaVar.p0 = z ? 0 : size - y;
        uiaVar.m0 = true;
        ijaVar.y0(false);
        uiaVar.m0 = false;
        uiaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i7 = ijaVar.s0;
        FrameLayout frameLayout2 = ijaVar.p1;
        nia niaVar = ijaVar.j1;
        int i8 = size2 - (i7 << 1);
        int Q = uiaVar.Q();
        ijaVar.E2 = Q;
        if (!niaVar.N && Q <= gl.M(20.0f) && !niaVar.e && !niaVar.O) {
            uiaVar.m0 = true;
            niaVar.k();
            uiaVar.m0 = false;
        }
        uiaVar.m0 = true;
        if (ijaVar.E2 <= gl.M(20.0f)) {
            if (!gl.E) {
                size3 -= ijaVar.d ? 0 : niaVar.getEmojiPadding();
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30);
            }
            int i9 = niaVar.e ? 8 : 0;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i9);
            }
            i3 = 8;
        } else {
            if (!niaVar.o()) {
                niaVar.k();
            }
            i3 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i10 = makeMeasureSpec;
        int i11 = size3;
        uiaVar.m0 = false;
        int childCount = uiaVar.getChildCount();
        while (i4 < childCount) {
            View childAt = uiaVar.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != i3) {
                if (!niaVar.n(childAt)) {
                    uiaVar.measureChildWithMargins(childAt, i, 0, i10, 0);
                } else if (!gl.E && !gl.P1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (gl.P1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(200.0f), uiaVar.getPaddingTop() + (i11 - ijaVar.x2.b)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(uiaVar.getPaddingTop() + (i11 - ijaVar.x2.b), TLObject.FLAG_30));
                }
            }
            i4++;
            uiaVar = this;
        }
        ijaVar.O0();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.w0.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.m0) {
            return;
        }
        super.requestLayout();
    }
}
