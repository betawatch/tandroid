// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.RectF;
import android.text.Spannable;
import android.text.TextPaint;
import android.view.Menu;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class f78 extends ChatActivityEnterView {
    public ValueAnimator Y7;
    public int Z7;
    public int a8;
    public int b8;
    public final /* synthetic */ m88 c8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f78(m88 m88Var, Activity activity, m88 m88Var2, pu0 pu0Var) {
        super(activity, m88Var2, null, true, pu0Var);
        this.c8 = m88Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void D2(int i, boolean z) {
        super.D2(i, z);
        X2();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean E1() {
        long messageMinPrice;
        int i;
        if (this.p2.getAlpha() < 0.5f) {
            o1();
            return false;
        }
        m88 m88Var = this.c8;
        if (!m88Var.y1.f) {
            return super.E1();
        }
        long j = m88Var.u3;
        messageMinPrice = m88Var.getMessageMinPrice();
        long max = Math.max(j, messageMinPrice);
        TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
        CharSequence j0 = y57.j0(textWithEntities, false, false, new TextPaint());
        int length = j0.length();
        int[] iArr = ce7.s1(m88Var.m2).U3;
        if (length > ((iArr == null || iArr.length <= 2) ? 400 : iArr[2])) {
            NumberTextView numberTextView = this.c0;
            if (numberTextView != null) {
                gl.B3(3.5f, numberTextView, null);
                try {
                    this.c0.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
            }
            return false;
        }
        if (!m88Var.v0(true)) {
            if (j0 instanceof Spannable) {
                Spannable spannable = (Spannable) j0;
                i = ((gm[]) spannable.getSpans(0, j0.length(), gm.class)).length + ((vv3[]) spannable.getSpans(0, j0.length(), vv3.class)).length;
            } else {
                i = 0;
            }
            int i2 = (int) max;
            if (i > ch5.b(m88Var.m2, i2, 2) || j0.length() > ch5.b(m88Var.m2, i2, 1)) {
                m88Var.H0();
                return false;
            }
        }
        m88Var.v0.n(textWithEntities, max);
        this.F0.setText("");
        gl.u1(this);
        m88Var.u3 = 0L;
        m88Var.h0(true);
        P(true);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void F0(Menu menu) {
        cv1.D6(menu, null, false, !this.c8.y1.f, true, true);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean F1(boolean z, int i, int i2, long j, boolean z2) {
        m88 m88Var = this.c8;
        if (!ce7.s1(m88Var.m2).x2()) {
            return super.F1(z, i, i2, j, z2);
        }
        i5.b(m88Var.m2);
        return false;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void I2(boolean z) {
        m88 m88Var = this.c8;
        J2(m88Var.p1 || m88Var.q1, z);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void S1(float f, float f2, float f3, boolean z) {
        LinearLayout linearLayout = this.c8.Q1;
        if (linearLayout != null) {
            linearLayout.setTranslationX((1.0f - f3) * f);
        }
        super.S1(f, f2, f3, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X2() {
        boolean z;
        uw1 uw1Var;
        m88 m88Var = this.c8;
        boolean z2 = m88Var.q2;
        if (!m88Var.L1.X0()) {
            f78 f78Var = m88Var.L1;
            if ((f78Var.Z2 || f78Var.d5 <= 0.0f) && ((uw1Var = this.f1) == null || uw1Var.getVisibility() != 0)) {
                z = false;
                m88Var.q2 = z;
                if (z2 == z) {
                    if (m88Var.u1) {
                        cfb cfbVar = ((teb) m88Var.A1).d;
                        cfbVar.I0 = z;
                        cfbVar.U();
                    }
                    invalidate();
                    m88Var.M0.invalidate();
                    return;
                }
                return;
            }
        }
        z = true;
        m88Var.q2 = z;
        if (z2 == z) {
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void Y0() {
        X2();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        TextView textView;
        TextView textView2;
        if (isEnabled()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        RectF rectF = gl.P;
        float width = getWidth();
        m88 m88Var = this.c8;
        rectF.set(0.0f, 0.0f, width + (m88Var.S1 != null ? this.E * 1.5f : 0.0f), getHeight());
        boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() == 0) {
            if (contains && (textView2 = m88Var.S1) != null) {
                textView2.setPressed(true);
            }
        } else if (motionEvent.getAction() == 1) {
            TextView textView3 = m88Var.S1;
            if (textView3 != null) {
                if (contains && textView3.isPressed()) {
                    m88Var.Y0();
                }
                m88Var.S1.setPressed(false);
            }
        } else if (motionEvent.getAction() == 3 && (textView = m88Var.S1) != null) {
            textView.setPressed(false);
        }
        TextView textView4 = m88Var.S1;
        return textView4 != null && textView4.isPressed();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean g2(Runnable runnable) {
        this.c8.d0(runnable);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final int getMessagesCount() {
        if (this.c8.y1.f) {
            return 1;
        }
        return super.getMessagesCount();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final long getStarsPrice() {
        long messageMinPrice;
        m88 m88Var = this.c8;
        if (!m88Var.y1.f) {
            return super.getStarsPrice();
        }
        messageMinPrice = m88Var.getMessageMinPrice();
        return Math.max(messageMinPrice, m88Var.u3);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void h1(int i, int i2) {
        m88 m88Var = this.c8;
        if (m88Var.L1 != null) {
            this.c4 = true;
            this.a8 = this.F0.getMeasuredHeight();
            this.b8 = this.F0.getScrollY();
            invalidate();
            m88Var.invalidate();
            this.Z7 = m88Var.L1.getBackgroundTop();
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean w() {
        return this.c8.v0(true);
    }
}
