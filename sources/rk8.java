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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class rk8 extends ChatActivityEnterView {
    public ValueAnimator r9;
    public int s9;
    public int t9;
    public int u9;
    public final /* synthetic */ xl8 v9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk8(xl8 xl8Var, Activity activity, xl8 xl8Var2, mw0 mw0Var) {
        super(activity, xl8Var2, null, true, mw0Var);
        this.v9 = xl8Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void E2(int i, boolean z) {
        super.E2(i, z);
        u3();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void G0(Menu menu) {
        zw1.K6(menu, null, false, !this.v9.s1.f, true, true);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean G1() {
        long messageMinPrice;
        int i;
        if (this.s2.getAlpha() < 0.5f) {
            q1();
            return false;
        }
        xl8 xl8Var = this.v9;
        if (!xl8Var.s1.f) {
            return super.G1();
        }
        long j = xl8Var.o3;
        messageMinPrice = xl8Var.getMessageMinPrice();
        long max = Math.max(j, messageMinPrice);
        TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
        CharSequence j0 = ug7.j0(textWithEntities, false, false, new TextPaint());
        int length = j0.length();
        int[] iArr = ep7.s1(xl8Var.g2).Z3;
        if (length > ((iArr == null || iArr.length <= 2) ? 400 : iArr[2])) {
            NumberTextView numberTextView = this.f0;
            if (numberTextView != null) {
                cm.D3(3.5f, numberTextView, null);
                try {
                    this.f0.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
            }
            return false;
        }
        if (!xl8Var.p0(true)) {
            if (j0 instanceof Spannable) {
                Spannable spannable = (Spannable) j0;
                i = ((cn[]) spannable.getSpans(0, j0.length(), cn.class)).length + ((j14[]) spannable.getSpans(0, j0.length(), j14.class)).length;
            } else {
                i = 0;
            }
            int i2 = (int) max;
            if (i > ir5.b(xl8Var.g2, i2, 2) || j0.length() > ir5.b(xl8Var.g2, i2, 1)) {
                xl8Var.B0();
                return false;
            }
        }
        xl8Var.p0.n(textWithEntities, max);
        this.I0.setText("");
        cm.w1(this);
        xl8Var.o3 = 0L;
        xl8Var.b0(true);
        P(true);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean H1(boolean z, int i, int i2, long j, boolean z2) {
        xl8 xl8Var = this.v9;
        if (!ep7.s1(xl8Var.g2).x2()) {
            return super.H1(z, i, i2, j, z2);
        }
        i5.b(xl8Var.g2);
        return false;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void I2(boolean z) {
        xl8 xl8Var = this.v9;
        J2(xl8Var.j1 || xl8Var.k1, z);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void U1(float f, float f2, float f3, boolean z) {
        LinearLayout linearLayout = this.v9.K1;
        if (linearLayout != null) {
            linearLayout.setTranslationX((1.0f - f3) * f);
        }
        super.U1(f, f2, f3, z);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void a1() {
        u3();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        TextView textView;
        TextView textView2;
        if (isEnabled()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        RectF rectF = cm.P;
        float width = getWidth();
        xl8 xl8Var = this.v9;
        rectF.set(0.0f, 0.0f, width + (xl8Var.M1 != null ? this.H * 1.5f : 0.0f), getHeight());
        boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() == 0) {
            if (contains && (textView2 = xl8Var.M1) != null) {
                textView2.setPressed(true);
            }
        } else if (motionEvent.getAction() == 1) {
            TextView textView3 = xl8Var.M1;
            if (textView3 != null) {
                if (contains && textView3.isPressed()) {
                    xl8Var.S0();
                }
                xl8Var.M1.setPressed(false);
            }
        } else if (motionEvent.getAction() == 3 && (textView = xl8Var.M1) != null) {
            textView.setPressed(false);
        }
        TextView textView4 = xl8Var.M1;
        return textView4 != null && textView4.isPressed();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final int getMessagesCount() {
        if (this.v9.s1.f) {
            return 1;
        }
        return super.getMessagesCount();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final long getStarsPrice() {
        long messageMinPrice;
        xl8 xl8Var = this.v9;
        if (!xl8Var.s1.f) {
            return super.getStarsPrice();
        }
        messageMinPrice = xl8Var.getMessageMinPrice();
        return Math.max(messageMinPrice, xl8Var.o3);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean i2(Runnable runnable) {
        this.v9.X(runnable);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void j1(int i, int i2) {
        xl8 xl8Var = this.v9;
        if (xl8Var.F1 != null) {
            this.f4 = true;
            this.t9 = this.I0.getMeasuredHeight();
            this.u9 = this.I0.getScrollY();
            invalidate();
            xl8Var.invalidate();
            this.s9 = xl8Var.F1.getBackgroundTop();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u3() {
        boolean z;
        vy1 vy1Var;
        xl8 xl8Var = this.v9;
        boolean z2 = xl8Var.k2;
        if (!xl8Var.F1.Z0()) {
            rk8 rk8Var = xl8Var.F1;
            if ((rk8Var.c3 || rk8Var.g5 <= 0.0f) && ((vy1Var = this.i1) == null || vy1Var.getVisibility() != 0)) {
                z = false;
                xl8Var.k2 = z;
                if (z2 == z) {
                    if (xl8Var.o1) {
                        kub kubVar = ((bub) xl8Var.u1).d;
                        kubVar.L0 = z;
                        kubVar.U();
                    }
                    invalidate();
                    xl8Var.G0.invalidate();
                    return;
                }
                return;
            }
        }
        z = true;
        xl8Var.k2 = z;
        if (z2 == z) {
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean w() {
        return this.v9.p0(true);
    }
}
