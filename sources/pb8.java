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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class pb8 extends ChatActivityEnterView {
    public ValueAnimator Z7;
    public int a8;
    public int b8;
    public int c8;
    public final /* synthetic */ wc8 d8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb8(wc8 wc8Var, Activity activity, wc8 wc8Var2, ov0 ov0Var) {
        super(activity, wc8Var2, null, true, ov0Var);
        this.d8 = wc8Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void B2(int i, boolean z) {
        super.B2(i, z);
        U2();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean D1() {
        long messageMinPrice;
        int i;
        if (this.p2.getAlpha() < 0.5f) {
            n1();
            return false;
        }
        wc8 wc8Var = this.d8;
        if (!wc8Var.I1.f) {
            return super.D1();
        }
        long j = wc8Var.E3;
        messageMinPrice = wc8Var.getMessageMinPrice();
        long max = Math.max(j, messageMinPrice);
        TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
        CharSequence j0 = e97.j0(textWithEntities, false, false, new TextPaint());
        int length = j0.length();
        int[] iArr = kh7.s1(wc8Var.w2).W3;
        if (length > ((iArr == null || iArr.length <= 2) ? 400 : iArr[2])) {
            NumberTextView numberTextView = this.c0;
            if (numberTextView != null) {
                pl.C3(3.5f, numberTextView, null);
                try {
                    this.c0.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
            }
            return false;
        }
        if (!wc8Var.x0(true)) {
            if (j0 instanceof Spannable) {
                Spannable spannable = (Spannable) j0;
                i = ((pm[]) spannable.getSpans(0, j0.length(), pm.class)).length + ((rx3[]) spannable.getSpans(0, j0.length(), rx3.class)).length;
            } else {
                i = 0;
            }
            int i2 = (int) max;
            if (i > hk5.b(wc8Var.w2, i2, 2) || j0.length() > hk5.b(wc8Var.w2, i2, 1)) {
                wc8Var.J0();
                return false;
            }
        }
        wc8Var.F0.n(textWithEntities, max);
        this.F0.setText("");
        pl.v1(this);
        wc8Var.E3 = 0L;
        wc8Var.j0(true);
        Q(true);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void E0(Menu menu) {
        bw1.E6(menu, null, false, !this.d8.I1.f, true, true);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean E1(boolean z, int i, int i2, long j, boolean z2) {
        wc8 wc8Var = this.d8;
        if (!kh7.s1(wc8Var.w2).x2()) {
            return super.E1(z, i, i2, j, z2);
        }
        i5.b(wc8Var.w2);
        return false;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void F2(boolean z) {
        wc8 wc8Var = this.d8;
        G2(wc8Var.z1 || wc8Var.A1, z);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void R1(float f, float f2, float f3, boolean z) {
        LinearLayout linearLayout = this.d8.a2;
        if (linearLayout != null) {
            linearLayout.setTranslationX((1.0f - f3) * f);
        }
        super.R1(f, f2, f3, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void U2() {
        boolean z;
        tx1 tx1Var;
        wc8 wc8Var = this.d8;
        boolean z2 = wc8Var.A2;
        if (!wc8Var.V1.W0()) {
            pb8 pb8Var = wc8Var.V1;
            if ((pb8Var.Z2 || pb8Var.d5 <= 0.0f) && ((tx1Var = this.f1) == null || tx1Var.getVisibility() != 0)) {
                z = false;
                wc8Var.A2 = z;
                if (z2 == z) {
                    if (wc8Var.E1) {
                        ujb ujbVar = ((ljb) wc8Var.K1).d;
                        ujbVar.I0 = z;
                        ujbVar.U();
                    }
                    invalidate();
                    wc8Var.W0.invalidate();
                    return;
                }
                return;
            }
        }
        z = true;
        wc8Var.A2 = z;
        if (z2 == z) {
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void X0() {
        U2();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        TextView textView;
        TextView textView2;
        if (isEnabled()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        RectF rectF = pl.P;
        float width = getWidth();
        wc8 wc8Var = this.d8;
        rectF.set(0.0f, 0.0f, width + (wc8Var.c2 != null ? this.E * 1.5f : 0.0f), getHeight());
        boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() == 0) {
            if (contains && (textView2 = wc8Var.c2) != null) {
                textView2.setPressed(true);
            }
        } else if (motionEvent.getAction() == 1) {
            TextView textView3 = wc8Var.c2;
            if (textView3 != null) {
                if (contains && textView3.isPressed()) {
                    wc8Var.a1();
                }
                wc8Var.c2.setPressed(false);
            }
        } else if (motionEvent.getAction() == 3 && (textView = wc8Var.c2) != null) {
            textView.setPressed(false);
        }
        TextView textView4 = wc8Var.c2;
        return textView4 != null && textView4.isPressed();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean f2(Runnable runnable) {
        this.d8.f0(runnable);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void g1(int i, int i2) {
        wc8 wc8Var = this.d8;
        if (wc8Var.V1 != null) {
            this.c4 = true;
            this.b8 = this.F0.getMeasuredHeight();
            this.c8 = this.F0.getScrollY();
            invalidate();
            wc8Var.invalidate();
            this.a8 = wc8Var.V1.getBackgroundTop();
        }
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
        wc8 wc8Var = this.d8;
        if (!wc8Var.I1.f) {
            return super.getStarsPrice();
        }
        messageMinPrice = wc8Var.getMessageMinPrice();
        return Math.max(messageMinPrice, wc8Var.E3);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean v() {
        return this.d8.x0(true);
    }
}
