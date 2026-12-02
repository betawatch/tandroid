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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class q98 extends ChatActivityEnterView {
    public ValueAnimator Y7;
    public int Z7;
    public int a8;
    public int b8;
    public final /* synthetic */ ya8 c8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q98(ya8 ya8Var, Activity activity, ya8 ya8Var2, bv0 bv0Var) {
        super(activity, ya8Var2, null, true, bv0Var);
        this.c8 = ya8Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean E1() {
        long messageMinPrice;
        int i;
        if (this.p2.getAlpha() < 0.5f) {
            o1();
            return false;
        }
        ya8 ya8Var = this.c8;
        if (!ya8Var.E1.f) {
            return super.E1();
        }
        long j = ya8Var.A3;
        messageMinPrice = ya8Var.getMessageMinPrice();
        long max = Math.max(j, messageMinPrice);
        TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
        CharSequence j0 = z77.j0(textWithEntities, false, false, new TextPaint());
        int length = j0.length();
        int[] iArr = fg7.s1(ya8Var.s2).U3;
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
        if (!ya8Var.v0(true)) {
            if (j0 instanceof Spannable) {
                Spannable spannable = (Spannable) j0;
                i = ((gm[]) spannable.getSpans(0, j0.length(), gm.class)).length + ((vw3[]) spannable.getSpans(0, j0.length(), vw3.class)).length;
            } else {
                i = 0;
            }
            int i2 = (int) max;
            if (i > dj5.b(ya8Var.s2, i2, 2) || j0.length() > dj5.b(ya8Var.s2, i2, 1)) {
                ya8Var.H0();
                return false;
            }
        }
        ya8Var.B0.n(textWithEntities, max);
        this.F0.setText("");
        gl.u1(this);
        ya8Var.A3 = 0L;
        ya8Var.h0(true);
        Q(true);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void E2(int i, boolean z) {
        super.E2(i, z);
        X2();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void F0(Menu menu) {
        ov1.E6(menu, null, false, !this.c8.E1.f, true, true);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean F1(boolean z, int i, int i2, long j, boolean z2) {
        ya8 ya8Var = this.c8;
        if (!fg7.s1(ya8Var.s2).x2()) {
            return super.F1(z, i, i2, j, z2);
        }
        i5.b(ya8Var.s2);
        return false;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void I2(boolean z) {
        ya8 ya8Var = this.c8;
        J2(ya8Var.v1 || ya8Var.w1, z);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void S1(float f, float f2, float f3, boolean z) {
        LinearLayout linearLayout = this.c8.W1;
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
        gx1 gx1Var;
        ya8 ya8Var = this.c8;
        boolean z2 = ya8Var.w2;
        if (!ya8Var.R1.X0()) {
            q98 q98Var = ya8Var.R1;
            if ((q98Var.Z2 || q98Var.d5 <= 0.0f) && ((gx1Var = this.f1) == null || gx1Var.getVisibility() != 0)) {
                z = false;
                ya8Var.w2 = z;
                if (z2 == z) {
                    if (ya8Var.A1) {
                        ohb ohbVar = ((fhb) ya8Var.G1).d;
                        ohbVar.I0 = z;
                        ohbVar.U();
                    }
                    invalidate();
                    ya8Var.S0.invalidate();
                    return;
                }
                return;
            }
        }
        z = true;
        ya8Var.w2 = z;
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
        ya8 ya8Var = this.c8;
        rectF.set(0.0f, 0.0f, width + (ya8Var.Y1 != null ? this.E * 1.5f : 0.0f), getHeight());
        boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() == 0) {
            if (contains && (textView2 = ya8Var.Y1) != null) {
                textView2.setPressed(true);
            }
        } else if (motionEvent.getAction() == 1) {
            TextView textView3 = ya8Var.Y1;
            if (textView3 != null) {
                if (contains && textView3.isPressed()) {
                    ya8Var.Y0();
                }
                ya8Var.Y1.setPressed(false);
            }
        } else if (motionEvent.getAction() == 3 && (textView = ya8Var.Y1) != null) {
            textView.setPressed(false);
        }
        TextView textView4 = ya8Var.Y1;
        return textView4 != null && textView4.isPressed();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final int getMessagesCount() {
        if (this.c8.E1.f) {
            return 1;
        }
        return super.getMessagesCount();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final long getStarsPrice() {
        long messageMinPrice;
        ya8 ya8Var = this.c8;
        if (!ya8Var.E1.f) {
            return super.getStarsPrice();
        }
        messageMinPrice = ya8Var.getMessageMinPrice();
        return Math.max(messageMinPrice, ya8Var.A3);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void h1(int i, int i2) {
        ya8 ya8Var = this.c8;
        if (ya8Var.R1 != null) {
            this.c4 = true;
            this.a8 = this.F0.getMeasuredHeight();
            this.b8 = this.F0.getScrollY();
            invalidate();
            ya8Var.invalidate();
            this.Z7 = ya8Var.R1.getBackgroundTop();
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean h2(Runnable runnable) {
        this.c8.d0(runnable);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean w() {
        return this.c8.v0(true);
    }
}
