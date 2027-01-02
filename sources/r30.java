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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class r30 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public int c;
    public int d;
    public final /* synthetic */ d40 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r30(d40 d40Var, Activity activity) {
        super(activity);
        this.e = d40Var;
        this.a = new RectF();
        this.b = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new oz(this, (byte) 1));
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
        d40 d40Var = this.e;
        l30 l30Var = d40Var.q1;
        s30 s30Var = d40Var.l1;
        boolean z = d40Var.m2;
        if (d40Var.p2.size() <= 1) {
            d40Var.t0.setBounds(0, (getMeasuredHeight() - d40Var.w1.getMeasuredHeight()) - d40Var.u0, getMeasuredWidth(), getMeasuredHeight());
            d40Var.t0.draw(canvas);
            if (z) {
                s30Var.setVisibility(8);
                return;
            }
            return;
        }
        if (l30Var.getVisibility() == 0) {
            int M = pm.M(13.0f);
            int translationY = (int) (l30Var.getTranslationY() + ((d40Var.s2 - d40Var.u0) - M));
            if (z) {
                translationY = (translationY - a.getCurrentActionBarHeight()) + pm.M(10.0f);
            }
            int M2 = pm.M(20.0f) + translationY;
            int M3 = pm.M(15.0f) + getMeasuredHeight();
            int i = d40Var.u0;
            int i2 = M3 + i;
            if (z || i + translationY >= a.getCurrentActionBarHeight()) {
                f = 0.0f;
                f2 = 1.0f;
            } else {
                float M4 = pm.M(4.0f) + M;
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - d40Var.u0) / M4);
                int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * f);
                translationY -= currentActionBarHeight;
                M2 -= currentActionBarHeight;
                i2 += currentActionBarHeight;
                f2 = 1.0f - f;
            }
            int i3 = (int) ((1.0f - f) * pm.m);
            int i4 = translationY + i3;
            int i5 = M2 + i3;
            d40Var.t0.setBounds(0, i4, getMeasuredWidth(), i2);
            d40Var.t0.draw(canvas);
            RectF rectF = this.a;
            if (z || f2 == 1.0f) {
                f3 = 20.0f;
                f4 = 4.0f;
            } else {
                f3 = 20.0f;
                eve.q0.setColor(eve.u0(eve.b5, d40Var.K0));
                f4 = 4.0f;
                rectF.set(d40Var.v0, d40Var.u0 + i4, getMeasuredWidth() - d40Var.v0, pm.M(24.0f) + d40Var.u0 + i4);
                canvas.drawRoundRect(rectF, pm.M(12.0f) * f2, pm.M(12.0f) * f2, eve.q0);
            }
            if (!z && f2 != 0.0f) {
                int M5 = pm.M(36.0f);
                rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, pm.M(f4) + i5);
                int u0 = eve.u0(eve.rj, d40Var.K0);
                int alpha = Color.alpha(u0);
                eve.q0.setColor(u0);
                eve.q0.setAlpha((int) (alpha * 1.0f * f2));
                canvas.drawRoundRect(rectF, pm.M(2.0f), pm.M(2.0f), eve.q0);
            }
            if (z) {
                s30Var.setVisibility(0);
                float max = Math.max(0.0f, vd4.A(1.0f, d40Var.J2, pm.M(6.0f), pm.M(f3) + ((i4 - pm.m) - d40Var.u0)) - s30Var.getTop());
                s30Var.setTranslationY(max);
                d40Var.m1.setTranslationY(max);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
    
        if (r5.getY() < (pm.M(12.0f) + r0.s2)) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0055, code lost:
    
        r0.dismiss();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0059, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r5.getY() < (getMeasuredHeight() - pm.M(((r0.E0() || r0.r2) ? 0 : 52) + jq7.U2))) goto L21;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            d40 d40Var = this.e;
            if (d40Var.s2 != 0 && d40Var.l1.getAlpha() == 0.0f) {
                if (d40Var.s1.b() > 0) {
                }
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        d40 d40Var = this.e;
        d40Var.Q0();
        d40Var.P0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        d40 d40Var = this.e;
        g30 g30Var = d40Var.w1;
        g30 g30Var2 = d40Var.a2;
        l30 l30Var = d40Var.q1;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        if (size != this.c || size2 != this.d) {
            if (g30Var2.getTag() != null) {
                d40Var.M0(false, false);
            }
            this.d = size2;
            this.c = size;
        }
        this.b = true;
        g30Var.setVisibility((d40Var.o1 || d40Var.d) ? 4 : 0);
        d40Var.n1.setVisibility(g30Var.getVisibility());
        int paddingTop = size - getPaddingTop();
        ((FrameLayout.LayoutParams) l30Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + pm.m;
        ((FrameLayout.LayoutParams) d40Var.m1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + pm.m;
        ((FrameLayout.LayoutParams) g30Var2.getLayoutParams()).topMargin = -getPaddingTop();
        int M2 = pm.M(jq7.I2 + ((d40Var.E0() || d40Var.r2) ? 0 : 52));
        if (d40Var.p2.size() > 1) {
            M2 += (pm.M(56.0f) * d40Var.p2.size()) + d40Var.u0;
        }
        if (d40Var.p1 || d40Var.d) {
            M = pm.M(8.0f);
        } else {
            if (M2 >= paddingTop) {
                M2 = (int) ((paddingTop / 5) * 3.5f);
            }
            M = pm.M(8.0f) + (paddingTop - M2);
            if (M > paddingTop - pm.M(((d40Var.E0() || d40Var.r2) ? 0 : 52) + jq7.z5)) {
                M = paddingTop - pm.M(((d40Var.E0() || d40Var.r2) ? 0 : 52) + jq7.z5);
            }
            if (M < 0) {
                M = 0;
            }
        }
        if (d40Var.n2) {
            M = 0;
        }
        if (l30Var.getPaddingTop() != M) {
            l30Var.setPadding(0, M, 0, (d40Var.p1 && d40Var.d) ? 0 : l30Var.getPaddingBottom());
        }
        this.b = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        getMeasuredHeight();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.e.L && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.b) {
            return;
        }
        super.requestLayout();
    }
}
