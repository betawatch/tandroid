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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class dm8 extends ChatActivityEnterView {
    public ValueAnimator A9;
    public int B9;
    public int C9;
    public int D9;
    public final /* synthetic */ jn8 E9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dm8(jn8 jn8Var, Activity activity, jn8 jn8Var2, lx0 lx0Var) {
        super(activity, jn8Var2, null, true, lx0Var);
        this.E9 = jn8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A3() {
        boolean z;
        tz1 tz1Var;
        jn8 jn8Var = this.E9;
        boolean z2 = jn8Var.k2;
        if (!jn8Var.F1.c1()) {
            dm8 dm8Var = jn8Var.F1;
            if ((dm8Var.c3 || dm8Var.g5 <= 0.0f) && ((tz1Var = this.i1) == null || tz1Var.getVisibility() != 0)) {
                z = false;
                jn8Var.k2 = z;
                if (z2 == z) {
                    if (jn8Var.o1) {
                        lwb lwbVar = ((cwb) jn8Var.u1).d;
                        lwbVar.L0 = z;
                        lwbVar.U();
                    }
                    invalidate();
                    jn8Var.G0.invalidate();
                    return;
                }
                return;
            }
        }
        z = true;
        jn8Var.k2 = z;
        if (z2 == z) {
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void H0(Menu menu) {
        yx1.L6(menu, null, false, !this.E9.s1.f, true, true);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean K1() {
        long messageMinPrice;
        int i;
        if (this.s2.getAlpha() < 0.5f) {
            u1();
            return false;
        }
        jn8 jn8Var = this.E9;
        if (!jn8Var.s1.f) {
            return super.K1();
        }
        long j = jn8Var.o3;
        messageMinPrice = jn8Var.getMessageMinPrice();
        long max = Math.max(j, messageMinPrice);
        TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
        CharSequence k0 = fi7.k0(textWithEntities, false, false, new TextPaint());
        int length = k0.length();
        int[] iArr = pq7.v1(jn8Var.g2).Z3;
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
        if (!jn8Var.p0(true)) {
            if (k0 instanceof Spannable) {
                Spannable spannable = (Spannable) k0;
                i = ((co[]) spannable.getSpans(0, k0.length(), co.class)).length + ((r24[]) spannable.getSpans(0, k0.length(), r24.class)).length;
            } else {
                i = 0;
            }
            int i2 = (int) max;
            if (i > ps5.b(jn8Var.g2, i2, 2) || k0.length() > ps5.b(jn8Var.g2, i2, 1)) {
                jn8Var.B0();
                return false;
            }
        }
        jn8Var.p0.n(textWithEntities, max);
        this.I0.setText("");
        cn.x1(this);
        jn8Var.o3 = 0L;
        jn8Var.b0(true);
        R(true);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void K2(int i, boolean z) {
        super.K2(i, z);
        A3();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean L1(boolean z, int i, int i2, long j, boolean z2) {
        jn8 jn8Var = this.E9;
        if (!pq7.v1(jn8Var.g2).A2()) {
            return super.L1(z, i, i2, j, z2);
        }
        i5.b(jn8Var.g2);
        return false;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void O2(boolean z) {
        jn8 jn8Var = this.E9;
        P2(jn8Var.j1 || jn8Var.k1, z);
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
        A3();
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
        jn8 jn8Var = this.E9;
        rectF.set(0.0f, 0.0f, width + (jn8Var.M1 != null ? this.H * 1.5f : 0.0f), getHeight());
        boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() == 0) {
            if (contains && (textView2 = jn8Var.M1) != null) {
                textView2.setPressed(true);
            }
        } else if (motionEvent.getAction() == 1) {
            TextView textView3 = jn8Var.M1;
            if (textView3 != null) {
                if (contains && textView3.isPressed()) {
                    jn8Var.S0();
                }
                jn8Var.M1.setPressed(false);
            }
        } else if (motionEvent.getAction() == 3 && (textView = jn8Var.M1) != null) {
            textView.setPressed(false);
        }
        TextView textView4 = jn8Var.M1;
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
        jn8 jn8Var = this.E9;
        if (!jn8Var.s1.f) {
            return super.getStarsPrice();
        }
        messageMinPrice = jn8Var.getMessageMinPrice();
        return Math.max(messageMinPrice, jn8Var.o3);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean m2(Runnable runnable) {
        this.E9.X(runnable);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void n1(int i, int i2) {
        jn8 jn8Var = this.E9;
        if (jn8Var.F1 != null) {
            this.f4 = true;
            this.C9 = this.I0.getMeasuredHeight();
            this.D9 = this.I0.getScrollY();
            invalidate();
            jn8Var.invalidate();
            this.B9 = jn8Var.F1.getBackgroundTop();
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean y() {
        return this.E9.p0(true);
    }
}
