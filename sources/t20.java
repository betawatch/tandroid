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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class t20 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public int c;
    public int d;
    public final /* synthetic */ f30 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t20(f30 f30Var, Activity activity) {
        super(activity);
        this.e = f30Var;
        this.a = new RectF();
        this.b = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new sy(this, (byte) 1));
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
        f30 f30Var = this.e;
        n20 n20Var = f30Var.n1;
        u20 u20Var = f30Var.i1;
        boolean z = f30Var.j2;
        if (f30Var.m2.size() <= 1) {
            f30Var.q0.setBounds(0, (getMeasuredHeight() - f30Var.t1.getMeasuredHeight()) - f30Var.r0, getMeasuredWidth(), getMeasuredHeight());
            f30Var.q0.draw(canvas);
            if (z) {
                u20Var.setVisibility(8);
                return;
            }
            return;
        }
        if (n20Var.getVisibility() == 0) {
            int M = ol.M(13.0f);
            int translationY = (int) (n20Var.getTranslationY() + ((f30Var.p2 - f30Var.r0) - M));
            if (z) {
                translationY = (translationY - a.getCurrentActionBarHeight()) + ol.M(10.0f);
            }
            int M2 = ol.M(20.0f) + translationY;
            int M3 = ol.M(15.0f) + getMeasuredHeight();
            int i = f30Var.r0;
            int i2 = M3 + i;
            if (z || i + translationY >= a.getCurrentActionBarHeight()) {
                f = 0.0f;
                f2 = 1.0f;
            } else {
                float M4 = ol.M(4.0f) + M;
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - f30Var.r0) / M4);
                int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * f);
                translationY -= currentActionBarHeight;
                M2 -= currentActionBarHeight;
                i2 += currentActionBarHeight;
                f2 = 1.0f - f;
            }
            int i3 = (int) ((1.0f - f) * ol.m);
            int i4 = translationY + i3;
            int i5 = M2 + i3;
            f30Var.q0.setBounds(0, i4, getMeasuredWidth(), i2);
            f30Var.q0.draw(canvas);
            RectF rectF = this.a;
            if (z || f2 == 1.0f) {
                f3 = 20.0f;
                f4 = 4.0f;
            } else {
                f3 = 20.0f;
                wtb.s0.setColor(wtb.v0(wtb.h5, f30Var.H0));
                f4 = 4.0f;
                rectF.set(f30Var.s0, f30Var.r0 + i4, getMeasuredWidth() - f30Var.s0, ol.M(24.0f) + f30Var.r0 + i4);
                canvas.drawRoundRect(rectF, ol.M(12.0f) * f2, ol.M(12.0f) * f2, wtb.s0);
            }
            if (!z && f2 != 0.0f) {
                int M5 = ol.M(36.0f);
                rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, ol.M(f4) + i5);
                int v0 = wtb.v0(wtb.zj, f30Var.H0);
                int alpha = Color.alpha(v0);
                wtb.s0.setColor(v0);
                wtb.s0.setAlpha((int) (alpha * 1.0f * f2));
                canvas.drawRoundRect(rectF, ol.M(2.0f), ol.M(2.0f), wtb.s0);
            }
            if (z) {
                u20Var.setVisibility(0);
                float max = Math.max(0.0f, ig4.A(1.0f, f30Var.G2, ol.M(6.0f), ol.M(f3) + ((i4 - ol.m) - f30Var.r0)) - u20Var.getTop());
                u20Var.setTranslationY(max);
                f30Var.j1.setTranslationY(max);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
    
        if (r5.getY() < (ol.M(12.0f) + r0.p2)) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0055, code lost:
    
        r0.dismiss();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0059, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r5.getY() < (getMeasuredHeight() - ol.M(((r0.D0() || r0.o2) ? 0 : 52) + ds7.U2))) goto L21;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            f30 f30Var = this.e;
            if (f30Var.p2 != 0 && f30Var.i1.getAlpha() == 0.0f) {
                if (f30Var.p1.b() > 0) {
                }
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        f30 f30Var = this.e;
        f30Var.P0();
        f30Var.O0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        f30 f30Var = this.e;
        i20 i20Var = f30Var.t1;
        i20 i20Var2 = f30Var.X1;
        n20 n20Var = f30Var.n1;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        if (size != this.c || size2 != this.d) {
            if (i20Var2.getTag() != null) {
                f30Var.L0(false, false);
            }
            this.d = size2;
            this.c = size;
        }
        this.b = true;
        i20Var.setVisibility((f30Var.l1 || f30Var.d) ? 4 : 0);
        f30Var.k1.setVisibility(i20Var.getVisibility());
        int paddingTop = size - getPaddingTop();
        ((FrameLayout.LayoutParams) n20Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + ol.m;
        ((FrameLayout.LayoutParams) f30Var.j1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + ol.m;
        ((FrameLayout.LayoutParams) i20Var2.getLayoutParams()).topMargin = -getPaddingTop();
        int M2 = ol.M(ds7.I2 + ((f30Var.D0() || f30Var.o2) ? 0 : 52));
        if (f30Var.m2.size() > 1) {
            M2 += (ol.M(56.0f) * f30Var.m2.size()) + f30Var.r0;
        }
        if (f30Var.m1 || f30Var.d) {
            M = ol.M(8.0f);
        } else {
            if (M2 >= paddingTop) {
                M2 = (int) ((paddingTop / 5) * 3.5f);
            }
            M = ol.M(8.0f) + (paddingTop - M2);
            if (M > paddingTop - ol.M(((f30Var.D0() || f30Var.o2) ? 0 : 52) + ds7.z5)) {
                M = paddingTop - ol.M(((f30Var.D0() || f30Var.o2) ? 0 : 52) + ds7.z5);
            }
            if (M < 0) {
                M = 0;
            }
        }
        if (f30Var.k2) {
            M = 0;
        }
        if (n20Var.getPaddingTop() != M) {
            n20Var.setPadding(0, M, 0, (f30Var.m1 && f30Var.d) ? 0 : n20Var.getPaddingBottom());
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
