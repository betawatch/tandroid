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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class m40 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public int c;
    public int d;
    public final /* synthetic */ y40 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m40(y40 y40Var, Activity activity) {
        super(activity);
        this.e = y40Var;
        this.a = new RectF();
        this.b = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new i00(this, (byte) 1));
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
        y40 y40Var = this.e;
        g40 g40Var = y40Var.q1;
        n40 n40Var = y40Var.l1;
        boolean z = y40Var.m2;
        if (y40Var.p2.size() <= 1) {
            y40Var.t0.setBounds(0, (getMeasuredHeight() - y40Var.w1.getMeasuredHeight()) - y40Var.u0, getMeasuredWidth(), getMeasuredHeight());
            y40Var.t0.draw(canvas);
            if (z) {
                n40Var.setVisibility(8);
                return;
            }
            return;
        }
        if (g40Var.getVisibility() == 0) {
            int M = an.M(13.0f);
            int translationY = (int) (g40Var.getTranslationY() + ((y40Var.s2 - y40Var.u0) - M));
            if (z) {
                translationY = (translationY - a.getCurrentActionBarHeight()) + an.M(10.0f);
            }
            int M2 = an.M(20.0f) + translationY;
            int M3 = an.M(15.0f) + getMeasuredHeight();
            int i = y40Var.u0;
            int i2 = M3 + i;
            if (z || i + translationY >= a.getCurrentActionBarHeight()) {
                f = 0.0f;
                f2 = 1.0f;
            } else {
                float M4 = an.M(4.0f) + M;
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - y40Var.u0) / M4);
                int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * f);
                translationY -= currentActionBarHeight;
                M2 -= currentActionBarHeight;
                i2 += currentActionBarHeight;
                f2 = 1.0f - f;
            }
            int i3 = (int) ((1.0f - f) * an.m);
            int i4 = translationY + i3;
            int i5 = M2 + i3;
            y40Var.t0.setBounds(0, i4, getMeasuredWidth(), i2);
            y40Var.t0.draw(canvas);
            RectF rectF = this.a;
            if (z || f2 == 1.0f) {
                f3 = 20.0f;
                f4 = 4.0f;
            } else {
                f3 = 20.0f;
                ord.q0.setColor(ord.u0(ord.b5, y40Var.K0));
                f4 = 4.0f;
                rectF.set(y40Var.v0, y40Var.u0 + i4, getMeasuredWidth() - y40Var.v0, an.M(24.0f) + y40Var.u0 + i4);
                canvas.drawRoundRect(rectF, an.M(12.0f) * f2, an.M(12.0f) * f2, ord.q0);
            }
            if (!z && f2 != 0.0f) {
                int M5 = an.M(36.0f);
                rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, an.M(f4) + i5);
                int u0 = ord.u0(ord.rj, y40Var.K0);
                int alpha = Color.alpha(u0);
                ord.q0.setColor(u0);
                ord.q0.setAlpha((int) (alpha * 1.0f * f2));
                canvas.drawRoundRect(rectF, an.M(2.0f), an.M(2.0f), ord.q0);
            }
            if (z) {
                n40Var.setVisibility(0);
                float max = Math.max(0.0f, kl4.z(1.0f, y40Var.J2, an.M(6.0f), an.M(f3) + ((i4 - an.m) - y40Var.u0)) - n40Var.getTop());
                n40Var.setTranslationY(max);
                y40Var.m1.setTranslationY(max);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
    
        if (r5.getY() < (an.M(12.0f) + r0.s2)) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0055, code lost:
    
        r0.dismiss();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0059, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r5.getY() < (getMeasuredHeight() - an.M(((r0.E0() || r0.r2) ? 0 : 52) + e38.U2))) goto L21;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            y40 y40Var = this.e;
            if (y40Var.s2 != 0 && y40Var.l1.getAlpha() == 0.0f) {
                if (y40Var.s1.b() > 0) {
                }
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        y40 y40Var = this.e;
        y40Var.Q0();
        y40Var.P0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        y40 y40Var = this.e;
        b40 b40Var = y40Var.w1;
        b40 b40Var2 = y40Var.a2;
        g40 g40Var = y40Var.q1;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        if (size != this.c || size2 != this.d) {
            if (b40Var2.getTag() != null) {
                y40Var.M0(false, false);
            }
            this.d = size2;
            this.c = size;
        }
        this.b = true;
        b40Var.setVisibility((y40Var.o1 || y40Var.d) ? 4 : 0);
        y40Var.n1.setVisibility(b40Var.getVisibility());
        int paddingTop = size - getPaddingTop();
        ((FrameLayout.LayoutParams) g40Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + an.m;
        ((FrameLayout.LayoutParams) y40Var.m1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + an.m;
        ((FrameLayout.LayoutParams) b40Var2.getLayoutParams()).topMargin = -getPaddingTop();
        int M2 = an.M(e38.I2 + ((y40Var.E0() || y40Var.r2) ? 0 : 52));
        if (y40Var.p2.size() > 1) {
            M2 += (an.M(56.0f) * y40Var.p2.size()) + y40Var.u0;
        }
        if (y40Var.p1 || y40Var.d) {
            M = an.M(8.0f);
        } else {
            if (M2 >= paddingTop) {
                M2 = (int) ((paddingTop / 5) * 3.5f);
            }
            M = an.M(8.0f) + (paddingTop - M2);
            if (M > paddingTop - an.M(((y40Var.E0() || y40Var.r2) ? 0 : 52) + e38.z5)) {
                M = paddingTop - an.M(((y40Var.E0() || y40Var.r2) ? 0 : 52) + e38.z5);
            }
            if (M < 0) {
                M = 0;
            }
        }
        if (y40Var.n2) {
            M = 0;
        }
        if (g40Var.getPaddingTop() != M) {
            g40Var.setPadding(0, M, 0, (y40Var.p1 && y40Var.d) ? 0 : g40Var.getPaddingBottom());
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
