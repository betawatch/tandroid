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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pha extends rqa {
    public boolean m0;
    public final RectF n0;
    public boolean o0;
    public int p0;
    public int q0;
    public int r0;
    public int s0;
    public int t0;
    public int u0;
    public final mm v0;
    public final /* synthetic */ dia w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pha(dia diaVar, Context context) {
        super(context, null);
        this.w0 = diaVar;
        this.m0 = false;
        this.n0 = new RectF();
        this.I = new oha(this, this);
        hl.B(xrb.v0(xrb.h5, diaVar.J0));
        this.v0 = new mm(this, 0L, 350L, v43.h);
    }

    @Override // rqa
    public final void J(Canvas canvas, ArrayList arrayList) {
        dia diaVar = this.w0;
        eha ehaVar = diaVar.B1;
        ra9 ra9Var = diaVar.z1;
        eha ehaVar2 = diaVar.A1;
        if (ehaVar2.getVisibility() == 0 && ehaVar2.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(ehaVar2.getX(), ehaVar2.getY());
            ehaVar2.draw(canvas);
            canvas.restore();
        }
        if (ra9Var.getVisibility() == 0 && ra9Var.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(ra9Var.getX(), ra9Var.getY());
            ra9Var.draw(canvas);
            canvas.restore();
        }
        if (ehaVar.getVisibility() != 0 || ehaVar.getAlpha() < 0.0f) {
            return;
        }
        canvas.save();
        canvas.translate(ehaVar.getX(), ehaVar.getY());
        ehaVar.draw(canvas);
        canvas.restore();
    }

    @Override // rqa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float paddingTop = getPaddingTop();
        dia diaVar = this.w0;
        canvas.clipRect(0.0f, paddingTop + diaVar.o2, getMeasuredWidth(), getMeasuredHeight() + diaVar.o2 + hl.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        jl0 jl0Var = this.w0.P2;
        if (!(view instanceof a34) || jl0Var == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        jl0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
        canvas.clipPath(jl0Var.m());
        jl0Var.draw(canvas);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // rqa
    public final trb getResourceProvider() {
        return this.w0.J0;
    }

    @Override // rqa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        hb hbVar = this.I;
        hbVar.b = this;
        hbVar.c();
    }

    @Override // rqa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.d();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        dia diaVar = this.w0;
        Drawable drawable = diaVar.M1;
        FrameLayout frameLayout = diaVar.w1;
        canvas.translate(0.0f, diaVar.o2);
        int M = hl.M(6.0f) + (diaVar.k2 - diaVar.t0) + this.p0;
        int M2 = ((diaVar.k2 - diaVar.t0) - hl.M(13.0f)) + this.p0;
        diaVar.S1 = M2;
        int M3 = hl.M(60.0f) + getMeasuredHeight();
        int i = diaVar.t0;
        int i2 = M3 + i;
        if (diaVar.W) {
            f = 0.0f;
        } else {
            int i3 = diaVar.B2.b;
            M += i3;
            f = this.v0.d(this.o0 && M2 + i < i3);
            M2 = hl.V1(f, M2 + i3, -i);
        }
        drawable.setBounds(0, M2, getMeasuredWidth(), i2);
        drawable.draw(canvas);
        float f2 = diaVar.t0 + M2 + diaVar.o2;
        if (diaVar.r1 != f2) {
            diaVar.r1 = f2;
            diaVar.l1.invalidate();
        }
        if (frameLayout != null) {
            if (M2 > diaVar.B2.b || frameLayout.getChildCount() <= 0) {
                frameLayout.setTranslationY(Math.max(0, ((M2 + diaVar.t0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            } else {
                frameLayout.setTranslationY(0.0f);
                w21 w21Var = w21.x;
                if (w21Var != null) {
                    a21 a21Var = w21Var.e;
                    if (a21Var != null) {
                        a21Var.setTop(true);
                    }
                    w21Var.b();
                }
            }
        }
        if (f < 1.0f) {
            int M4 = hl.M(36.0f);
            float measuredWidth = (getMeasuredWidth() - M4) / 2;
            float f3 = M;
            float measuredWidth2 = (getMeasuredWidth() + M4) / 2;
            float M5 = hl.M(4.0f) + M;
            RectF rectF = this.n0;
            rectF.set(measuredWidth, f3, measuredWidth2, M5);
            xrb.s0.setColor(xrb.v0(xrb.zj, diaVar.J0));
            xrb.s0.setAlpha((int) ((1.0f - f) * r2.getAlpha()));
            canvas.drawRoundRect(rectF, hl.M(2.0f), hl.M(2.0f), xrb.s0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        boolean z = hl.B(xrb.v0(xrb.h5, diaVar.J0)) > 0.721f && 0.0f > ((float) diaVar.B2.b) * 0.5f;
        if (z != ((systemUiVisibility & TLObject.FLAG_13) > 0)) {
            setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
        canvas.restore();
        this.q0 = this.p0;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.o0;
        dia diaVar = this.w0;
        if (z) {
            if (motionEvent.getAction() == 0 && diaVar.k2 != 0 && motionEvent.getY() < diaVar.k2 - hl.M(30.0f)) {
                diaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && motionEvent.getY() < this.p0 - hl.M(30.0f)) {
            diaVar.dismiss();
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
    @Override // rqa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        dia diaVar = this.w0;
        iha ihaVar = diaVar.n1;
        int max = (diaVar.d || Q > hl.M(20.0f) || hl.E) ? 0 : Math.max(diaVar.B2.d, ihaVar.getEmojiPadding());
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
                int i13 = i12 & lq7.w1;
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
                            i8 = se4.f(i4, max, i2, measuredHeight3);
                            i9 = layoutParams.bottomMargin;
                        }
                        if (ihaVar != null && ihaVar.l(childAt)) {
                            if (hl.P1()) {
                                measuredHeight = getMeasuredHeight() + Q;
                                measuredHeight2 = childAt.getMeasuredHeight();
                            } else {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            }
                            i10 = measuredHeight - measuredHeight2;
                        }
                        if (childAt == diaVar.s1) {
                            i10 += diaVar.B2.d;
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                    } else {
                        i8 = ((((i4 - max) - (this.p0 + i2)) - measuredHeight3) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (ihaVar != null) {
                        if (hl.P1()) {
                        }
                        i10 = measuredHeight - measuredHeight2;
                    }
                    if (childAt == diaVar.s1) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                } else {
                    i5 = (((i3 - i) - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = diaVar.u0;
                }
                i7 = i5 - i6;
                if (i13 == 16) {
                }
                i10 = i8 - i9;
                if (ihaVar != null) {
                }
                if (childAt == diaVar.s1) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        R();
        diaVar.U0();
        diaVar.V0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        pha phaVar = this;
        dia diaVar = phaVar.w0;
        eha ehaVar = diaVar.B1;
        FrameLayout frameLayout = diaVar.X1;
        eha ehaVar2 = diaVar.A1;
        ra9 ra9Var = diaVar.z1;
        int size = phaVar.getLayoutParams().height > 0 ? phaVar.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i4 = 0;
        diaVar.C1.G = phaVar.getLayoutParams().height <= 0;
        diaVar.E1.G = phaVar.getLayoutParams().height <= 0;
        if (!diaVar.W) {
            phaVar.m0 = true;
            int i5 = diaVar.u0;
            phaVar.setPadding(i5, diaVar.B2.b, i5, 0);
            phaVar.m0 = false;
        }
        int paddingTop = size - phaVar.getPaddingTop();
        int y = jl9.y(103.0f, Math.max(2, (int) Math.ceil(Math.max(diaVar.H1.b(), diaVar.F1.b() - 1) / 4.0f)), hl.M(48.0f) + hl.M(103.0f)) + diaVar.t0;
        if (ra9Var.getVisibility() != 8) {
            int y2 = jl9.y(103.0f, Math.max(2, (int) Math.ceil((diaVar.G1.b() - 1) / 4.0f)), hl.M(48.0f) + hl.M(103.0f)) + diaVar.t0;
            if (y2 > y) {
                y = hl.V1(ra9Var.getAlpha(), y, y2);
            }
        }
        int i6 = y < paddingTop ? 0 : paddingTop - ((paddingTop / 5) * 3);
        int M = hl.M((frameLayout != null ? 48 : 0) + 100) + diaVar.B2.d;
        if (ehaVar2.getPaddingTop() != i6 || ehaVar2.getPaddingBottom() != M) {
            phaVar.m0 = true;
            ehaVar2.setPadding(0, i6, 0, M);
            ra9Var.setPadding(0, i6, 0, M);
            phaVar.m0 = false;
        }
        if (diaVar.d && phaVar.getLayoutParams().height <= 0 && ehaVar.getPaddingTop() != i6) {
            phaVar.m0 = true;
            ehaVar.setPadding(0, 0, 0, hl.M((frameLayout == null ? 0 : 48) + 60) + diaVar.B2.d);
            phaVar.m0 = false;
        }
        boolean z = y >= size;
        phaVar.o0 = z;
        phaVar.p0 = z ? 0 : size - y;
        phaVar.m0 = true;
        diaVar.E0(false);
        phaVar.m0 = false;
        phaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i7 = diaVar.u0;
        FrameLayout frameLayout2 = diaVar.t1;
        iha ihaVar = diaVar.n1;
        int i8 = size2 - (i7 << 1);
        int Q = phaVar.Q();
        diaVar.I2 = Q;
        if (!ihaVar.O && Q <= hl.M(20.0f) && !ihaVar.e && !ihaVar.P) {
            phaVar.m0 = true;
            ihaVar.j();
            phaVar.m0 = false;
        }
        phaVar.m0 = true;
        if (diaVar.I2 <= hl.M(20.0f)) {
            if (!hl.E) {
                size3 -= diaVar.d ? 0 : ihaVar.getEmojiPadding();
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30);
            }
            int i9 = ihaVar.e ? 8 : 0;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i9);
            }
            i3 = 8;
        } else {
            if (!ihaVar.m()) {
                ihaVar.j();
            }
            i3 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i10 = makeMeasureSpec;
        int i11 = size3;
        phaVar.m0 = false;
        int childCount = phaVar.getChildCount();
        while (i4 < childCount) {
            View childAt = phaVar.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != i3) {
                if (!ihaVar.l(childAt)) {
                    phaVar.measureChildWithMargins(childAt, i, 0, i10, 0);
                } else if (!hl.E && !hl.P1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (hl.P1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(hl.M(200.0f), phaVar.getPaddingTop() + (i11 - diaVar.B2.b)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(phaVar.getPaddingTop() + (i11 - diaVar.B2.b), TLObject.FLAG_30));
                }
            }
            i4++;
            phaVar = this;
        }
        diaVar.U0();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.w0.J && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.m0) {
            return;
        }
        super.requestLayout();
    }
}
