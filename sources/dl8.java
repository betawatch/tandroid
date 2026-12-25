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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class dl8 extends ChatActivityEnterView {
    public ValueAnimator A9;
    public int B9;
    public int C9;
    public int D9;
    public final /* synthetic */ jm8 E9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dl8(jm8 jm8Var, Activity activity, jm8 jm8Var2, kx0 kx0Var) {
        super(activity, jm8Var2, null, true, kx0Var);
        this.E9 = jm8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B3() {
        boolean z;
        rz1 rz1Var;
        jm8 jm8Var = this.E9;
        boolean z2 = jm8Var.k2;
        if (!jm8Var.F1.c1()) {
            dl8 dl8Var = jm8Var.F1;
            if ((dl8Var.c3 || dl8Var.g5 <= 0.0f) && ((rz1Var = this.i1) == null || rz1Var.getVisibility() != 0)) {
                z = false;
                jm8Var.k2 = z;
                if (z2 == z) {
                    if (jm8Var.o1) {
                        nvb nvbVar = ((evb) jm8Var.u1).d;
                        nvbVar.L0 = z;
                        nvbVar.U();
                    }
                    invalidate();
                    jm8Var.G0.invalidate();
                    return;
                }
                return;
            }
        }
        z = true;
        jm8Var.k2 = z;
        if (z2 == z) {
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void H0(Menu menu) {
        wx1.L6(menu, null, false, !this.E9.s1.f, true, true);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean K1() {
        long messageMinPrice;
        int i;
        if (this.s2.getAlpha() < 0.5f) {
            u1();
            return false;
        }
        jm8 jm8Var = this.E9;
        if (!jm8Var.s1.f) {
            return super.K1();
        }
        long j = jm8Var.o3;
        messageMinPrice = jm8Var.getMessageMinPrice();
        long max = Math.max(j, messageMinPrice);
        TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
        CharSequence k0 = qh7.k0(textWithEntities, false, false, new TextPaint());
        int length = k0.length();
        int[] iArr = cq7.w1(jm8Var.g2).Z3;
        if (length > ((iArr == null || iArr.length <= 2) ? 400 : iArr[2])) {
            NumberTextView numberTextView = this.f0;
            if (numberTextView != null) {
                cn.E3(3.5f, numberTextView, null);
                try {
                    this.f0.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
            }
            return false;
        }
        if (!jm8Var.p0(true)) {
            if (k0 instanceof Spannable) {
                Spannable spannable = (Spannable) k0;
                i = ((co[]) spannable.getSpans(0, k0.length(), co.class)).length + ((p24[]) spannable.getSpans(0, k0.length(), p24.class)).length;
            } else {
                i = 0;
            }
            int i2 = (int) max;
            if (i > ls5.b(jm8Var.g2, i2, 2) || k0.length() > ls5.b(jm8Var.g2, i2, 1)) {
                jm8Var.B0();
                return false;
            }
        }
        jm8Var.p0.n(textWithEntities, max);
        this.I0.setText("");
        cn.x1(this);
        jm8Var.o3 = 0L;
        jm8Var.b0(true);
        R(true);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void K2(int i, boolean z) {
        super.K2(i, z);
        B3();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean L1(boolean z, int i, int i2, long j, boolean z2) {
        jm8 jm8Var = this.E9;
        if (!cq7.w1(jm8Var.g2).B2()) {
            return super.L1(z, i, i2, j, z2);
        }
        i5.b(jm8Var.g2);
        return false;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void P2(boolean z) {
        jm8 jm8Var = this.E9;
        Q2(jm8Var.j1 || jm8Var.k1, z);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void Y1(float f, float f2, float f3, boolean z) {
        LinearLayout linearLayout = this.E9.K1;
        if (linearLayout != null) {
            linearLayout.setTranslationX((1.0f - f3) * f);
        }
        super.Y1(f, f2, f3, z);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void d1() {
        B3();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        TextView textView;
        TextView textView2;
        if (isEnabled()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        RectF rectF = cn.P;
        float width = getWidth();
        jm8 jm8Var = this.E9;
        rectF.set(0.0f, 0.0f, width + (jm8Var.M1 != null ? this.H * 1.5f : 0.0f), getHeight());
        boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() == 0) {
            if (contains && (textView2 = jm8Var.M1) != null) {
                textView2.setPressed(true);
            }
        } else if (motionEvent.getAction() == 1) {
            TextView textView3 = jm8Var.M1;
            if (textView3 != null) {
                if (contains && textView3.isPressed()) {
                    jm8Var.S0();
                }
                jm8Var.M1.setPressed(false);
            }
        } else if (motionEvent.getAction() == 3 && (textView = jm8Var.M1) != null) {
            textView.setPressed(false);
        }
        TextView textView4 = jm8Var.M1;
        return textView4 != null && textView4.isPressed();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final int getMessagesCount() {
        if (this.E9.s1.f) {
            return 1;
        }
        return super.getMessagesCount();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final long getStarsPrice() {
        long messageMinPrice;
        jm8 jm8Var = this.E9;
        if (!jm8Var.s1.f) {
            return super.getStarsPrice();
        }
        messageMinPrice = jm8Var.getMessageMinPrice();
        return Math.max(messageMinPrice, jm8Var.o3);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean m2(Runnable runnable) {
        this.E9.X(runnable);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void n1(int i, int i2) {
        jm8 jm8Var = this.E9;
        if (jm8Var.F1 != null) {
            this.f4 = true;
            this.C9 = this.I0.getMeasuredHeight();
            this.D9 = this.I0.getScrollY();
            invalidate();
            jm8Var.invalidate();
            this.B9 = jm8Var.F1.getBackgroundTop();
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean y() {
        return this.E9.p0(true);
    }
}
