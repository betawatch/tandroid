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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class fa8 extends ChatActivityEnterView {
    public ValueAnimator Z7;
    public int a8;
    public int b8;
    public int c8;
    public final /* synthetic */ nb8 d8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa8(nb8 nb8Var, Activity activity, nb8 nb8Var2, nv0 nv0Var) {
        super(activity, nb8Var2, null, true, nv0Var);
        this.d8 = nb8Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void D2(int i, boolean z) {
        super.D2(i, z);
        W2();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean E1() {
        long messageMinPrice;
        int i;
        if (this.p2.getAlpha() < 0.5f) {
            o1();
            return false;
        }
        nb8 nb8Var = this.d8;
        if (!nb8Var.I1.f) {
            return super.E1();
        }
        long j = nb8Var.E3;
        messageMinPrice = nb8Var.getMessageMinPrice();
        long max = Math.max(j, messageMinPrice);
        TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
        CharSequence j0 = s87.j0(textWithEntities, false, false, new TextPaint());
        int length = j0.length();
        int[] iArr = yg7.s1(nb8Var.w2).U3;
        if (length > ((iArr == null || iArr.length <= 2) ? 400 : iArr[2])) {
            NumberTextView numberTextView = this.c0;
            if (numberTextView != null) {
                ol.B3(3.5f, numberTextView, null);
                try {
                    this.c0.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
            }
            return false;
        }
        if (!nb8Var.x0(true)) {
            if (j0 instanceof Spannable) {
                Spannable spannable = (Spannable) j0;
                i = ((om[]) spannable.getSpans(0, j0.length(), om.class)).length + ((px3[]) spannable.getSpans(0, j0.length(), px3.class)).length;
            } else {
                i = 0;
            }
            int i2 = (int) max;
            if (i > xj5.b(nb8Var.w2, i2, 2) || j0.length() > xj5.b(nb8Var.w2, i2, 1)) {
                nb8Var.J0();
                return false;
            }
        }
        nb8Var.F0.n(textWithEntities, max);
        this.F0.setText("");
        ol.u1(this);
        nb8Var.E3 = 0L;
        nb8Var.j0(true);
        Q(true);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void F0(Menu menu) {
        bw1.E6(menu, null, false, !this.d8.I1.f, true, true);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean F1(boolean z, int i, int i2, long j, boolean z2) {
        nb8 nb8Var = this.d8;
        if (!yg7.s1(nb8Var.w2).w2()) {
            return super.F1(z, i, i2, j, z2);
        }
        i5.b(nb8Var.w2);
        return false;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void H2(boolean z) {
        nb8 nb8Var = this.d8;
        I2(nb8Var.z1 || nb8Var.A1, z);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void S1(float f, float f2, float f3, boolean z) {
        LinearLayout linearLayout = this.d8.a2;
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
    public final void W2() {
        boolean z;
        tx1 tx1Var;
        nb8 nb8Var = this.d8;
        boolean z2 = nb8Var.A2;
        if (!nb8Var.V1.X0()) {
            fa8 fa8Var = nb8Var.V1;
            if ((fa8Var.Z2 || fa8Var.d5 <= 0.0f) && ((tx1Var = this.f1) == null || tx1Var.getVisibility() != 0)) {
                z = false;
                nb8Var.A2 = z;
                if (z2 == z) {
                    if (nb8Var.E1) {
                        gib gibVar = ((xhb) nb8Var.K1).d;
                        gibVar.I0 = z;
                        gibVar.U();
                    }
                    invalidate();
                    nb8Var.W0.invalidate();
                    return;
                }
                return;
            }
        }
        z = true;
        nb8Var.A2 = z;
        if (z2 == z) {
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void Y0() {
        W2();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        TextView textView;
        TextView textView2;
        if (isEnabled()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        RectF rectF = ol.P;
        float width = getWidth();
        nb8 nb8Var = this.d8;
        rectF.set(0.0f, 0.0f, width + (nb8Var.c2 != null ? this.E * 1.5f : 0.0f), getHeight());
        boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() == 0) {
            if (contains && (textView2 = nb8Var.c2) != null) {
                textView2.setPressed(true);
            }
        } else if (motionEvent.getAction() == 1) {
            TextView textView3 = nb8Var.c2;
            if (textView3 != null) {
                if (contains && textView3.isPressed()) {
                    nb8Var.a1();
                }
                nb8Var.c2.setPressed(false);
            }
        } else if (motionEvent.getAction() == 3 && (textView = nb8Var.c2) != null) {
            textView.setPressed(false);
        }
        TextView textView4 = nb8Var.c2;
        return textView4 != null && textView4.isPressed();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean g2(Runnable runnable) {
        this.d8.f0(runnable);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final int getMessagesCount() {
        if (this.d8.I1.f) {
            return 1;
        }
        return super.getMessagesCount();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final long getStarsPrice() {
        long messageMinPrice;
        nb8 nb8Var = this.d8;
        if (!nb8Var.I1.f) {
            return super.getStarsPrice();
        }
        messageMinPrice = nb8Var.getMessageMinPrice();
        return Math.max(messageMinPrice, nb8Var.E3);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void h1(int i, int i2) {
        nb8 nb8Var = this.d8;
        if (nb8Var.V1 != null) {
            this.c4 = true;
            this.b8 = this.F0.getMeasuredHeight();
            this.c8 = this.F0.getScrollY();
            invalidate();
            nb8Var.invalidate();
            this.a8 = nb8Var.V1.getBackgroundTop();
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean v() {
        return this.d8.x0(true);
    }
}
