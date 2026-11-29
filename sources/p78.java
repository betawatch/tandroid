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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class p78 extends ChatActivityEnterView {
    public ValueAnimator g8;
    public int h8;
    public int i8;
    public int j8;
    public final /* synthetic */ x88 k8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p78(x88 x88Var, Activity activity, x88 x88Var2, pv0 pv0Var) {
        super(activity, x88Var2, null, true, pv0Var);
        this.k8 = x88Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void F0(Menu menu) {
        zv1.E6(menu, null, false, !this.k8.E1.f, true, true);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean G1() {
        long messageMinPrice;
        int i;
        if (this.p2.getAlpha() < 0.5f) {
            q1();
            return false;
        }
        x88 x88Var = this.k8;
        if (!x88Var.E1.f) {
            return super.G1();
        }
        long j = x88Var.A3;
        messageMinPrice = x88Var.getMessageMinPrice();
        long max = Math.max(j, messageMinPrice);
        TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
        CharSequence j0 = s67.j0(textWithEntities, false, false, new TextPaint());
        int length = j0.length();
        int[] iArr = ye7.t1(x88Var.s2).U3;
        if (length > ((iArr == null || iArr.length <= 2) ? 400 : iArr[2])) {
            NumberTextView numberTextView = this.c0;
            if (numberTextView != null) {
                hm.A3(3.5f, numberTextView, null);
                try {
                    this.c0.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
            }
            return false;
        }
        if (!x88Var.v0(true)) {
            if (j0 instanceof Spannable) {
                Spannable spannable = (Spannable) j0;
                i = ((hn[]) spannable.getSpans(0, j0.length(), hn.class)).length + ((rw3[]) spannable.getSpans(0, j0.length(), rw3.class)).length;
            } else {
                i = 0;
            }
            int i2 = (int) max;
            if (i > xh5.b(x88Var.s2, i2, 2) || j0.length() > xh5.b(x88Var.s2, i2, 1)) {
                x88Var.H0();
                return false;
            }
        }
        x88Var.B0.n(textWithEntities, max);
        this.F0.setText("");
        hm.t1(this);
        x88Var.A3 = 0L;
        x88Var.h0(true);
        P(true);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean H1(boolean z, int i, int i2, long j, boolean z2) {
        x88 x88Var = this.k8;
        if (!ye7.t1(x88Var.s2).y2()) {
            return super.H1(z, i, i2, j, z2);
        }
        i5.b(x88Var.s2);
        return false;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void H2(int i, boolean z) {
        super.H2(i, z);
        b3();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void M2(boolean z) {
        x88 x88Var = this.k8;
        N2(x88Var.v1 || x88Var.w1, z);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void U1(float f, float f2, float f3, boolean z) {
        LinearLayout linearLayout = this.k8.W1;
        if (linearLayout != null) {
            linearLayout.setTranslationX((1.0f - f3) * f);
        }
        super.U1(f, f2, f3, z);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void Z0() {
        b3();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b3() {
        boolean z;
        sx1 sx1Var;
        x88 x88Var = this.k8;
        boolean z2 = x88Var.w2;
        if (!x88Var.R1.Y0()) {
            p78 p78Var = x88Var.R1;
            if ((p78Var.Z2 || p78Var.d5 <= 0.0f) && ((sx1Var = this.f1) == null || sx1Var.getVisibility() != 0)) {
                z = false;
                x88Var.w2 = z;
                if (z2 == z) {
                    if (x88Var.A1) {
                        lfb lfbVar = ((cfb) x88Var.G1).d;
                        lfbVar.I0 = z;
                        lfbVar.U();
                    }
                    invalidate();
                    x88Var.S0.invalidate();
                    return;
                }
                return;
            }
        }
        z = true;
        x88Var.w2 = z;
        if (z2 == z) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        TextView textView;
        TextView textView2;
        if (isEnabled()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        RectF rectF = hm.P;
        float width = getWidth();
        x88 x88Var = this.k8;
        rectF.set(0.0f, 0.0f, width + (x88Var.Y1 != null ? this.E * 1.5f : 0.0f), getHeight());
        boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() == 0) {
            if (contains && (textView2 = x88Var.Y1) != null) {
                textView2.setPressed(true);
            }
        } else if (motionEvent.getAction() == 1) {
            TextView textView3 = x88Var.Y1;
            if (textView3 != null) {
                if (contains && textView3.isPressed()) {
                    x88Var.Y0();
                }
                x88Var.Y1.setPressed(false);
            }
        } else if (motionEvent.getAction() == 3 && (textView = x88Var.Y1) != null) {
            textView.setPressed(false);
        }
        TextView textView4 = x88Var.Y1;
        return textView4 != null && textView4.isPressed();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final int getMessagesCount() {
        if (this.k8.E1.f) {
            return 1;
        }
        return super.getMessagesCount();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final long getStarsPrice() {
        long messageMinPrice;
        x88 x88Var = this.k8;
        if (!x88Var.E1.f) {
            return super.getStarsPrice();
        }
        messageMinPrice = x88Var.getMessageMinPrice();
        return Math.max(messageMinPrice, x88Var.A3);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean i2(Runnable runnable) {
        this.k8.d0(runnable);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void j1(int i, int i2) {
        x88 x88Var = this.k8;
        if (x88Var.R1 != null) {
            this.c4 = true;
            this.i8 = this.F0.getMeasuredHeight();
            this.j8 = this.F0.getScrollY();
            invalidate();
            x88Var.invalidate();
            this.h8 = x88Var.R1.getBackgroundTop();
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean v() {
        return this.k8.v0(true);
    }
}
