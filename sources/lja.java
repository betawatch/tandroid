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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class lja extends psa {
    public final /* synthetic */ zja A0;
    public boolean q0;
    public final RectF r0;
    public boolean s0;
    public int t0;
    public int u0;
    public int v0;
    public int w0;
    public int x0;
    public int y0;
    public final um z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lja(zja zjaVar, Context context) {
        super(context, null);
        this.A0 = zjaVar;
        this.q0 = false;
        this.r0 = new RectF();
        this.I = new kja(this, this);
        pl.B(wtb.v0(wtb.h5, zjaVar.H0));
        this.z0 = new um(this, 0L, 350L, k63.h);
    }

    @Override // psa
    public final void K(Canvas canvas, ArrayList arrayList) {
        zja zjaVar = this.A0;
        zia ziaVar = zjaVar.x1;
        mc9 mc9Var = zjaVar.v1;
        zia ziaVar2 = zjaVar.w1;
        if (ziaVar2.getVisibility() == 0 && ziaVar2.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(ziaVar2.getX(), ziaVar2.getY());
            ziaVar2.draw(canvas);
            canvas.restore();
        }
        if (mc9Var.getVisibility() == 0 && mc9Var.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(mc9Var.getX(), mc9Var.getY());
            mc9Var.draw(canvas);
            canvas.restore();
        }
        if (ziaVar.getVisibility() != 0 || ziaVar.getAlpha() < 0.0f) {
            return;
        }
        canvas.save();
        canvas.translate(ziaVar.getX(), ziaVar.getY());
        ziaVar.draw(canvas);
        canvas.restore();
    }

    @Override // psa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float paddingTop = getPaddingTop();
        zja zjaVar = this.A0;
        canvas.clipRect(0.0f, paddingTop + zjaVar.k2, getMeasuredWidth(), getMeasuredHeight() + zjaVar.k2 + pl.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        hm0 hm0Var = this.A0.L2;
        if (!(view instanceof s44) || hm0Var == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        hm0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
        canvas.clipPath(hm0Var.m());
        hm0Var.draw(canvas);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // psa
    public final stb getResourceProvider() {
        return this.A0.H0;
    }

    @Override // psa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        hb hbVar = this.I;
        hbVar.b = this;
        hbVar.c();
    }

    @Override // psa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.d();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        zja zjaVar = this.A0;
        Drawable drawable = zjaVar.I1;
        FrameLayout frameLayout = zjaVar.s1;
        canvas.translate(0.0f, zjaVar.k2);
        int M = pl.M(6.0f) + (zjaVar.g2 - zjaVar.r0) + this.t0;
        int M2 = ((zjaVar.g2 - zjaVar.r0) - pl.M(13.0f)) + this.t0;
        zjaVar.O1 = M2;
        int M3 = pl.M(60.0f) + getMeasuredHeight();
        int i = zjaVar.r0;
        int i2 = M3 + i;
        if (zjaVar.V) {
            f = 0.0f;
        } else {
            int i3 = zjaVar.x2.b;
            M += i3;
            f = this.z0.d(this.s0 && M2 + i < i3);
            M2 = pl.W1(f, M2 + i3, -i);
        }
        drawable.setBounds(0, M2, getMeasuredWidth(), i2);
        drawable.draw(canvas);
        float f2 = zjaVar.r0 + M2 + zjaVar.k2;
        if (zjaVar.n1 != f2) {
            zjaVar.n1 = f2;
            zjaVar.h1.invalidate();
        }
        if (frameLayout != null) {
            if (M2 > zjaVar.x2.b || frameLayout.getChildCount() <= 0) {
                frameLayout.setTranslationY(Math.max(0, ((M2 + zjaVar.r0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            } else {
                frameLayout.setTranslationY(0.0f);
                u31 u31Var = u31.x;
                if (u31Var != null) {
                    y21 y21Var = u31Var.e;
                    if (y21Var != null) {
                        y21Var.setTop(true);
                    }
                    u31Var.b();
                }
            }
        }
        if (f < 1.0f) {
            int M4 = pl.M(36.0f);
            float measuredWidth = (getMeasuredWidth() - M4) / 2;
            float f3 = M;
            float measuredWidth2 = (getMeasuredWidth() + M4) / 2;
            float M5 = pl.M(4.0f) + M;
            RectF rectF = this.r0;
            rectF.set(measuredWidth, f3, measuredWidth2, M5);
            wtb.s0.setColor(wtb.v0(wtb.zj, zjaVar.H0));
            wtb.s0.setAlpha((int) ((1.0f - f) * r2.getAlpha()));
            canvas.drawRoundRect(rectF, pl.M(2.0f), pl.M(2.0f), wtb.s0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        boolean z = pl.B(wtb.v0(wtb.h5, zjaVar.H0)) > 0.721f && 0.0f > ((float) zjaVar.x2.b) * 0.5f;
        if (z != ((systemUiVisibility & TLObject.FLAG_13) > 0)) {
            setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
        canvas.restore();
        this.u0 = this.t0;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.s0;
        zja zjaVar = this.A0;
        if (z) {
            if (motionEvent.getAction() == 0 && zjaVar.g2 != 0 && motionEvent.getY() < zjaVar.g2 - pl.M(30.0f)) {
                zjaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && motionEvent.getY() < this.t0 - pl.M(30.0f)) {
            zjaVar.dismiss();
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
    @Override // psa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        int R = R();
        zja zjaVar = this.A0;
        eja ejaVar = zjaVar.j1;
        int max = (zjaVar.d || R > pl.M(20.0f) || pl.E) ? 0 : Math.max(zjaVar.x2.d, ejaVar.getEmojiPadding());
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
                int i13 = i12 & es7.w1;
                int i14 = i12 & 7;
                if (i14 == 1) {
                    i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i14 != 5) {
                    i7 = getPaddingLeft() + layoutParams.leftMargin;
                    if (i13 == 16) {
                        if (i13 == 48) {
                            i10 = this.t0 + getPaddingTop() + layoutParams.topMargin;
                        } else if (i13 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = en4.f(i4, max, i2, measuredHeight3);
                            i9 = layoutParams.bottomMargin;
                        }
                        if (ejaVar != null && ejaVar.n(childAt)) {
                            if (pl.Q1()) {
                                measuredHeight = getMeasuredHeight() + R;
                                measuredHeight2 = childAt.getMeasuredHeight();
                            } else {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            }
                            i10 = measuredHeight - measuredHeight2;
                        }
                        if (childAt == zjaVar.o1) {
                            i10 += zjaVar.x2.d;
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                    } else {
                        i8 = ((((i4 - max) - (this.t0 + i2)) - measuredHeight3) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (ejaVar != null) {
                        if (pl.Q1()) {
                        }
                        i10 = measuredHeight - measuredHeight2;
                    }
                    if (childAt == zjaVar.o1) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                } else {
                    i5 = (((i3 - i) - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = zjaVar.s0;
                }
                i7 = i5 - i6;
                if (i13 == 16) {
                }
                i10 = i8 - i9;
                if (ejaVar != null) {
                }
                if (childAt == zjaVar.o1) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        S();
        zjaVar.O0();
        zjaVar.P0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        lja ljaVar = this;
        zja zjaVar = ljaVar.A0;
        zia ziaVar = zjaVar.x1;
        FrameLayout frameLayout = zjaVar.T1;
        zia ziaVar2 = zjaVar.w1;
        mc9 mc9Var = zjaVar.v1;
        int size = ljaVar.getLayoutParams().height > 0 ? ljaVar.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i4 = 0;
        zjaVar.y1.G = ljaVar.getLayoutParams().height <= 0;
        zjaVar.A1.G = ljaVar.getLayoutParams().height <= 0;
        if (!zjaVar.V) {
            ljaVar.q0 = true;
            int i5 = zjaVar.s0;
            ljaVar.setPadding(i5, zjaVar.x2.b, i5, 0);
            ljaVar.q0 = false;
        }
        int paddingTop = size - ljaVar.getPaddingTop();
        int x = ep9.x(103.0f, Math.max(2, (int) Math.ceil(Math.max(zjaVar.D1.b(), zjaVar.B1.b() - 1) / 4.0f)), pl.M(48.0f) + pl.M(103.0f)) + zjaVar.r0;
        if (mc9Var.getVisibility() != 8) {
            int x2 = ep9.x(103.0f, Math.max(2, (int) Math.ceil((zjaVar.C1.b() - 1) / 4.0f)), pl.M(48.0f) + pl.M(103.0f)) + zjaVar.r0;
            if (x2 > x) {
                x = pl.W1(mc9Var.getAlpha(), x, x2);
            }
        }
        int i6 = x < paddingTop ? 0 : paddingTop - ((paddingTop / 5) * 3);
        int M = pl.M((frameLayout != null ? 48 : 0) + 100) + zjaVar.x2.d;
        if (ziaVar2.getPaddingTop() != i6 || ziaVar2.getPaddingBottom() != M) {
            ljaVar.q0 = true;
            ziaVar2.setPadding(0, i6, 0, M);
            mc9Var.setPadding(0, i6, 0, M);
            ljaVar.q0 = false;
        }
        if (zjaVar.d && ljaVar.getLayoutParams().height <= 0 && ziaVar.getPaddingTop() != i6) {
            ljaVar.q0 = true;
            ziaVar.setPadding(0, 0, 0, pl.M((frameLayout == null ? 0 : 48) + 60) + zjaVar.x2.d);
            ljaVar.q0 = false;
        }
        boolean z = x >= size;
        ljaVar.s0 = z;
        ljaVar.t0 = z ? 0 : size - x;
        ljaVar.q0 = true;
        zjaVar.y0(false);
        ljaVar.q0 = false;
        ljaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i7 = zjaVar.s0;
        FrameLayout frameLayout2 = zjaVar.p1;
        eja ejaVar = zjaVar.j1;
        int i8 = size2 - (i7 << 1);
        int R = ljaVar.R();
        zjaVar.E2 = R;
        if (!ejaVar.N && R <= pl.M(20.0f) && !ejaVar.e && !ejaVar.O) {
            ljaVar.q0 = true;
            ejaVar.k();
            ljaVar.q0 = false;
        }
        ljaVar.q0 = true;
        if (zjaVar.E2 <= pl.M(20.0f)) {
            if (!pl.E) {
                size3 -= zjaVar.d ? 0 : ejaVar.getEmojiPadding();
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30);
            }
            int i9 = ejaVar.e ? 8 : 0;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i9);
            }
            i3 = 8;
        } else {
            if (!ejaVar.o()) {
                ejaVar.k();
            }
            i3 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i10 = makeMeasureSpec;
        int i11 = size3;
        ljaVar.q0 = false;
        int childCount = ljaVar.getChildCount();
        while (i4 < childCount) {
            View childAt = ljaVar.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != i3) {
                if (!ejaVar.n(childAt)) {
                    ljaVar.measureChildWithMargins(childAt, i, 0, i10, 0);
                } else if (!pl.E && !pl.Q1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (pl.Q1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(pl.M(200.0f), ljaVar.getPaddingTop() + (i11 - zjaVar.x2.b)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ljaVar.getPaddingTop() + (i11 - zjaVar.x2.b), TLObject.FLAG_30));
                }
            }
            i4++;
            ljaVar = this;
        }
        zjaVar.O0();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.A0.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.q0) {
            return;
        }
        super.requestLayout();
    }
}
