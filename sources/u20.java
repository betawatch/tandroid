// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class u20 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public int c;
    public int d;
    public final /* synthetic */ g30 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u20(g30 g30Var, Activity activity) {
        super(activity);
        this.e = g30Var;
        this.a = new RectF();
        this.b = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new ty(this, (byte) 1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        g30 g30Var = this.e;
        o20 o20Var = g30Var.n1;
        v20 v20Var = g30Var.i1;
        boolean z = g30Var.j2;
        if (g30Var.m2.size() <= 1) {
            g30Var.q0.setBounds(0, (getMeasuredHeight() - g30Var.t1.getMeasuredHeight()) - g30Var.r0, getMeasuredWidth(), getMeasuredHeight());
            g30Var.q0.draw(canvas);
            if (z) {
                v20Var.setVisibility(8);
                return;
            }
            return;
        }
        if (o20Var.getVisibility() == 0) {
            int M = pl.M(13.0f);
            int translationY = (int) (o20Var.getTranslationY() + ((g30Var.p2 - g30Var.r0) - M));
            if (z) {
                translationY = (translationY - a.getCurrentActionBarHeight()) + pl.M(10.0f);
            }
            int M2 = pl.M(20.0f) + translationY;
            int M3 = pl.M(15.0f) + getMeasuredHeight();
            int i = g30Var.r0;
            int i2 = M3 + i;
            if (z || i + translationY >= a.getCurrentActionBarHeight()) {
                f = 0.0f;
                f2 = 1.0f;
            } else {
                float M4 = pl.M(4.0f) + M;
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - g30Var.r0) / M4);
                int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * f);
                translationY -= currentActionBarHeight;
                M2 -= currentActionBarHeight;
                i2 += currentActionBarHeight;
                f2 = 1.0f - f;
            }
            int i3 = (int) ((1.0f - f) * pl.m);
            int i4 = translationY + i3;
            int i5 = M2 + i3;
            g30Var.q0.setBounds(0, i4, getMeasuredWidth(), i2);
            g30Var.q0.draw(canvas);
            RectF rectF = this.a;
            if (z || f2 == 1.0f) {
                f3 = 20.0f;
                f4 = 4.0f;
            } else {
                f3 = 20.0f;
                wtb.s0.setColor(wtb.v0(wtb.h5, g30Var.H0));
                f4 = 4.0f;
                rectF.set(g30Var.s0, g30Var.r0 + i4, getMeasuredWidth() - g30Var.s0, pl.M(24.0f) + g30Var.r0 + i4);
                canvas.drawRoundRect(rectF, pl.M(12.0f) * f2, pl.M(12.0f) * f2, wtb.s0);
            }
            if (!z && f2 != 0.0f) {
                int M5 = pl.M(36.0f);
                rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, pl.M(f4) + i5);
                int v0 = wtb.v0(wtb.zj, g30Var.H0);
                int alpha = Color.alpha(v0);
                wtb.s0.setColor(v0);
                wtb.s0.setAlpha((int) (alpha * 1.0f * f2));
                canvas.drawRoundRect(rectF, pl.M(2.0f), pl.M(2.0f), wtb.s0);
            }
            if (z) {
                v20Var.setVisibility(0);
                float max = Math.max(0.0f, en4.z(1.0f, g30Var.G2, pl.M(6.0f), pl.M(f3) + ((i4 - pl.m) - g30Var.r0)) - v20Var.getTop());
                v20Var.setTranslationY(max);
                g30Var.j1.setTranslationY(max);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
    
        if (r5.getY() < (pl.M(12.0f) + r0.p2)) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0055, code lost:
    
        r0.dismiss();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0059, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r5.getY() < (getMeasuredHeight() - pl.M(((r0.D0() || r0.o2) ? 0 : 52) + es7.U2))) goto L21;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            g30 g30Var = this.e;
            if (g30Var.p2 != 0 && g30Var.i1.getAlpha() == 0.0f) {
                if (g30Var.p1.b() > 0) {
                }
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        g30 g30Var = this.e;
        g30Var.P0();
        g30Var.O0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        g30 g30Var = this.e;
        j20 j20Var = g30Var.t1;
        j20 j20Var2 = g30Var.X1;
        o20 o20Var = g30Var.n1;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        if (size != this.c || size2 != this.d) {
            if (j20Var2.getTag() != null) {
                g30Var.L0(false, false);
            }
            this.d = size2;
            this.c = size;
        }
        this.b = true;
        j20Var.setVisibility((g30Var.l1 || g30Var.d) ? 4 : 0);
        g30Var.k1.setVisibility(j20Var.getVisibility());
        int paddingTop = size - getPaddingTop();
        ((FrameLayout.LayoutParams) o20Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + pl.m;
        ((FrameLayout.LayoutParams) g30Var.j1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + pl.m;
        ((FrameLayout.LayoutParams) j20Var2.getLayoutParams()).topMargin = -getPaddingTop();
        int M2 = pl.M(es7.I2 + ((g30Var.D0() || g30Var.o2) ? 0 : 52));
        if (g30Var.m2.size() > 1) {
            M2 += (pl.M(56.0f) * g30Var.m2.size()) + g30Var.r0;
        }
        if (g30Var.m1 || g30Var.d) {
            M = pl.M(8.0f);
        } else {
            if (M2 >= paddingTop) {
                M2 = (int) ((paddingTop / 5) * 3.5f);
            }
            M = pl.M(8.0f) + (paddingTop - M2);
            if (M > paddingTop - pl.M(((g30Var.D0() || g30Var.o2) ? 0 : 52) + es7.z5)) {
                M = paddingTop - pl.M(((g30Var.D0() || g30Var.o2) ? 0 : 52) + es7.z5);
            }
            if (M < 0) {
                M = 0;
            }
        }
        if (g30Var.k2) {
            M = 0;
        }
        if (o20Var.getPaddingTop() != M) {
            o20Var.setPadding(0, M, 0, (g30Var.m1 && g30Var.d) ? 0 : o20Var.getPaddingBottom());
        }
        this.b = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        getMeasuredHeight();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.e.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.b) {
            return;
        }
        super.requestLayout();
    }
}
