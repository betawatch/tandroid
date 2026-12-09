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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class bd8 extends ChatActivityEnterView {
    public ValueAnimator X7;
    public int Y7;
    public int Z7;
    public int a8;
    public final /* synthetic */ ie8 b8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd8(ie8 ie8Var, Activity activity, ie8 ie8Var2, yv0 yv0Var) {
        super(activity, ie8Var2, null, true, yv0Var);
        this.b8 = ie8Var;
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
        ie8 ie8Var = this.b8;
        if (!ie8Var.o1.f) {
            return super.D1();
        }
        long j = ie8Var.k3;
        messageMinPrice = ie8Var.getMessageMinPrice();
        long max = Math.max(j, messageMinPrice);
        TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
        CharSequence j0 = pa7.j0(textWithEntities, false, false, new TextPaint());
        int length = j0.length();
        int[] iArr = xi7.s1(ie8Var.c2).W3;
        if (length > ((iArr == null || iArr.length <= 2) ? 400 : iArr[2])) {
            NumberTextView numberTextView = this.c0;
            if (numberTextView != null) {
                bm.D3(3.5f, numberTextView, null);
                try {
                    this.c0.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
            }
            return false;
        }
        if (!ie8Var.p0(true)) {
            if (j0 instanceof Spannable) {
                Spannable spannable = (Spannable) j0;
                i = ((bn[]) spannable.getSpans(0, j0.length(), bn.class)).length + ((ay3[]) spannable.getSpans(0, j0.length(), ay3.class)).length;
            } else {
                i = 0;
            }
            int i2 = (int) max;
            if (i > rl5.b(ie8Var.c2, i2, 2) || j0.length() > rl5.b(ie8Var.c2, i2, 1)) {
                ie8Var.B0();
                return false;
            }
        }
        ie8Var.l0.n(textWithEntities, max);
        this.F0.setText("");
        bm.w1(this);
        ie8Var.k3 = 0L;
        ie8Var.b0(true);
        Q(true);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void E0(Menu menu) {
        kw1.E6(menu, null, false, !this.b8.o1.f, true, true);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean E1(boolean z, int i, int i2, long j, boolean z2) {
        ie8 ie8Var = this.b8;
        if (!xi7.s1(ie8Var.c2).x2()) {
            return super.E1(z, i, i2, j, z2);
        }
        i5.b(ie8Var.c2);
        return false;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void F2(boolean z) {
        ie8 ie8Var = this.b8;
        G2(ie8Var.f1 || ie8Var.g1, z);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void R1(float f, float f2, float f3, boolean z) {
        LinearLayout linearLayout = this.b8.G1;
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
        dy1 dy1Var;
        ie8 ie8Var = this.b8;
        boolean z2 = ie8Var.g2;
        if (!ie8Var.B1.W0()) {
            bd8 bd8Var = ie8Var.B1;
            if ((bd8Var.Z2 || bd8Var.d5 <= 0.0f) && ((dy1Var = this.f1) == null || dy1Var.getVisibility() != 0)) {
                z = false;
                ie8Var.g2 = z;
                if (z2 == z) {
                    if (ie8Var.k1) {
                        zkb zkbVar = ((qkb) ie8Var.q1).d;
                        zkbVar.I0 = z;
                        zkbVar.U();
                    }
                    invalidate();
                    ie8Var.C0.invalidate();
                    return;
                }
                return;
            }
        }
        z = true;
        ie8Var.g2 = z;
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
        RectF rectF = bm.P;
        float width = getWidth();
        ie8 ie8Var = this.b8;
        rectF.set(0.0f, 0.0f, width + (ie8Var.I1 != null ? this.E * 1.5f : 0.0f), getHeight());
        boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() == 0) {
            if (contains && (textView2 = ie8Var.I1) != null) {
                textView2.setPressed(true);
            }
        } else if (motionEvent.getAction() == 1) {
            TextView textView3 = ie8Var.I1;
            if (textView3 != null) {
                if (contains && textView3.isPressed()) {
                    ie8Var.S0();
                }
                ie8Var.I1.setPressed(false);
            }
        } else if (motionEvent.getAction() == 3 && (textView = ie8Var.I1) != null) {
            textView.setPressed(false);
        }
        TextView textView4 = ie8Var.I1;
        return textView4 != null && textView4.isPressed();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean f2(Runnable runnable) {
        this.b8.X(runnable);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void g1(int i, int i2) {
        ie8 ie8Var = this.b8;
        if (ie8Var.B1 != null) {
            this.c4 = true;
            this.Z7 = this.F0.getMeasuredHeight();
            this.a8 = this.F0.getScrollY();
            invalidate();
            ie8Var.invalidate();
            this.Y7 = ie8Var.B1.getBackgroundTop();
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final int getMessagesCount() {
        if (this.b8.o1.f) {
            return 1;
        }
        return super.getMessagesCount();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final long getStarsPrice() {
        long messageMinPrice;
        ie8 ie8Var = this.b8;
        if (!ie8Var.o1.f) {
            return super.getStarsPrice();
        }
        messageMinPrice = ie8Var.getMessageMinPrice();
        return Math.max(messageMinPrice, ie8Var.k3);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean w() {
        return this.b8.p0(true);
    }
}
