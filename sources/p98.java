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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class p98 extends ChatActivityEnterView {
    public ValueAnimator Y7;
    public int Z7;
    public int a8;
    public int b8;
    public final /* synthetic */ xa8 c8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p98(xa8 xa8Var, Activity activity, xa8 xa8Var2, bv0 bv0Var) {
        super(activity, xa8Var2, null, true, bv0Var);
        this.c8 = xa8Var;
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
        xa8 xa8Var = this.c8;
        if (!xa8Var.E1.f) {
            return super.E1();
        }
        long j = xa8Var.A3;
        messageMinPrice = xa8Var.getMessageMinPrice();
        long max = Math.max(j, messageMinPrice);
        TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
        CharSequence j0 = a87.j0(textWithEntities, false, false, new TextPaint());
        int length = j0.length();
        int[] iArr = fg7.s1(xa8Var.s2).U3;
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
        if (!xa8Var.v0(true)) {
            if (j0 instanceof Spannable) {
                Spannable spannable = (Spannable) j0;
                i = ((gm[]) spannable.getSpans(0, j0.length(), gm.class)).length + ((ww3[]) spannable.getSpans(0, j0.length(), ww3.class)).length;
            } else {
                i = 0;
            }
            int i2 = (int) max;
            if (i > ej5.b(xa8Var.s2, i2, 2) || j0.length() > ej5.b(xa8Var.s2, i2, 1)) {
                xa8Var.H0();
                return false;
            }
        }
        xa8Var.B0.n(textWithEntities, max);
        this.F0.setText("");
        gl.u1(this);
        xa8Var.A3 = 0L;
        xa8Var.h0(true);
        Q(true);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void F0(Menu menu) {
        ov1.D6(menu, null, false, !this.c8.E1.f, true, true);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean F1(boolean z, int i, int i2, long j, boolean z2) {
        xa8 xa8Var = this.c8;
        if (!fg7.s1(xa8Var.s2).x2()) {
            return super.F1(z, i, i2, j, z2);
        }
        i5.b(xa8Var.s2);
        return false;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void H2(boolean z) {
        xa8 xa8Var = this.c8;
        I2(xa8Var.v1 || xa8Var.w1, z);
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
    public final void W2() {
        boolean z;
        gx1 gx1Var;
        xa8 xa8Var = this.c8;
        boolean z2 = xa8Var.w2;
        if (!xa8Var.R1.X0()) {
            p98 p98Var = xa8Var.R1;
            if ((p98Var.Z2 || p98Var.d5 <= 0.0f) && ((gx1Var = this.f1) == null || gx1Var.getVisibility() != 0)) {
                z = false;
                xa8Var.w2 = z;
                if (z2 == z) {
                    if (xa8Var.A1) {
                        nhb nhbVar = ((ehb) xa8Var.G1).d;
                        nhbVar.I0 = z;
                        nhbVar.U();
                    }
                    invalidate();
                    xa8Var.S0.invalidate();
                    return;
                }
                return;
            }
        }
        z = true;
        xa8Var.w2 = z;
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
        RectF rectF = gl.P;
        float width = getWidth();
        xa8 xa8Var = this.c8;
        rectF.set(0.0f, 0.0f, width + (xa8Var.Y1 != null ? this.E * 1.5f : 0.0f), getHeight());
        boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() == 0) {
            if (contains && (textView2 = xa8Var.Y1) != null) {
                textView2.setPressed(true);
            }
        } else if (motionEvent.getAction() == 1) {
            TextView textView3 = xa8Var.Y1;
            if (textView3 != null) {
                if (contains && textView3.isPressed()) {
                    xa8Var.Y0();
                }
                xa8Var.Y1.setPressed(false);
            }
        } else if (motionEvent.getAction() == 3 && (textView = xa8Var.Y1) != null) {
            textView.setPressed(false);
        }
        TextView textView4 = xa8Var.Y1;
        return textView4 != null && textView4.isPressed();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean g2(Runnable runnable) {
        this.c8.d0(runnable);
        return true;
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
        xa8 xa8Var = this.c8;
        if (!xa8Var.E1.f) {
            return super.getStarsPrice();
        }
        messageMinPrice = xa8Var.getMessageMinPrice();
        return Math.max(messageMinPrice, xa8Var.A3);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void h1(int i, int i2) {
        xa8 xa8Var = this.c8;
        if (xa8Var.R1 != null) {
            this.c4 = true;
            this.a8 = this.F0.getMeasuredHeight();
            this.b8 = this.F0.getScrollY();
            invalidate();
            xa8Var.invalidate();
            this.Z7 = xa8Var.R1.getBackgroundTop();
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean w() {
        return this.c8.v0(true);
    }
}
