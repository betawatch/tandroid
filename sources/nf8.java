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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class nf8 extends ChatActivityEnterView {
    public ValueAnimator A9;
    public int B9;
    public int C9;
    public int D9;
    public final /* synthetic */ tg8 E9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nf8(tg8 tg8Var, Activity activity, tg8 tg8Var2, gw0 gw0Var) {
        super(activity, tg8Var2, null, true, gw0Var);
        this.E9 = tg8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A3() {
        boolean z;
        tx1 tx1Var;
        tg8 tg8Var = this.E9;
        boolean z2 = tg8Var.k2;
        if (!tg8Var.F1.c1()) {
            nf8 nf8Var = tg8Var.F1;
            if ((nf8Var.c3 || nf8Var.g5 <= 0.0f) && ((tx1Var = this.i1) == null || tx1Var.getVisibility() != 0)) {
                z = false;
                tg8Var.k2 = z;
                if (z2 == z) {
                    if (tg8Var.o1) {
                        lmb lmbVar = ((cmb) tg8Var.u1).d;
                        lmbVar.L0 = z;
                        lmbVar.U();
                    }
                    invalidate();
                    tg8Var.G0.invalidate();
                    return;
                }
                return;
            }
        }
        z = true;
        tg8Var.k2 = z;
        if (z2 == z) {
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void H0(Menu menu) {
        yv1.M6(menu, null, false, !this.E9.s1.f, true, true);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean K1() {
        long messageMinPrice;
        int i;
        if (this.s2.getAlpha() < 0.5f) {
            u1();
            return false;
        }
        tg8 tg8Var = this.E9;
        if (!tg8Var.s1.f) {
            return super.K1();
        }
        long j = tg8Var.o3;
        messageMinPrice = tg8Var.getMessageMinPrice();
        long max = Math.max(j, messageMinPrice);
        TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
        CharSequence k0 = dc7.k0(textWithEntities, false, false, new TextPaint());
        int length = k0.length();
        int[] iArr = mk7.w1(tg8Var.g2).Z3;
        if (length > ((iArr == null || iArr.length <= 2) ? 400 : iArr[2])) {
            NumberTextView numberTextView = this.f0;
            if (numberTextView != null) {
                nm.F3(3.5f, numberTextView, null);
                try {
                    this.f0.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
            }
            return false;
        }
        if (!tg8Var.p0(true)) {
            if (k0 instanceof Spannable) {
                Spannable spannable = (Spannable) k0;
                i = ((nn[]) spannable.getSpans(0, k0.length(), nn.class)).length + ((lz3[]) spannable.getSpans(0, k0.length(), lz3.class)).length;
            } else {
                i = 0;
            }
            int i2 = (int) max;
            if (i > tm5.b(tg8Var.g2, i2, 2) || k0.length() > tm5.b(tg8Var.g2, i2, 1)) {
                tg8Var.B0();
                return false;
            }
        }
        tg8Var.p0.n(textWithEntities, max);
        this.I0.setText("");
        nm.x1(this);
        tg8Var.o3 = 0L;
        tg8Var.b0(true);
        Q(true);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void K2(int i, boolean z) {
        super.K2(i, z);
        A3();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean L1(boolean z, int i, int i2, long j, boolean z2) {
        tg8 tg8Var = this.E9;
        if (!mk7.w1(tg8Var.g2).B2()) {
            return super.L1(z, i, i2, j, z2);
        }
        csg.b(tg8Var.g2);
        return false;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void O2(boolean z) {
        tg8 tg8Var = this.E9;
        P2(tg8Var.j1 || tg8Var.k1, z);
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
        RectF rectF = nm.P;
        float width = getWidth();
        tg8 tg8Var = this.E9;
        rectF.set(0.0f, 0.0f, width + (tg8Var.M1 != null ? this.H * 1.5f : 0.0f), getHeight());
        boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() == 0) {
            if (contains && (textView2 = tg8Var.M1) != null) {
                textView2.setPressed(true);
            }
        } else if (motionEvent.getAction() == 1) {
            TextView textView3 = tg8Var.M1;
            if (textView3 != null) {
                if (contains && textView3.isPressed()) {
                    tg8Var.S0();
                }
                tg8Var.M1.setPressed(false);
            }
        } else if (motionEvent.getAction() == 3 && (textView = tg8Var.M1) != null) {
            textView.setPressed(false);
        }
        TextView textView4 = tg8Var.M1;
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
        tg8 tg8Var = this.E9;
        if (!tg8Var.s1.f) {
            return super.getStarsPrice();
        }
        messageMinPrice = tg8Var.getMessageMinPrice();
        return Math.max(messageMinPrice, tg8Var.o3);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean m2(Runnable runnable) {
        this.E9.X(runnable);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void n1(int i, int i2) {
        tg8 tg8Var = this.E9;
        if (tg8Var.F1 != null) {
            this.f4 = true;
            this.C9 = this.I0.getMeasuredHeight();
            this.D9 = this.I0.getScrollY();
            invalidate();
            tg8Var.invalidate();
            this.B9 = tg8Var.F1.getBackgroundTop();
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean x() {
        return this.E9.p0(true);
    }
}
