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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class pf8 extends ChatActivityEnterView {
    public ValueAnimator W7;
    public int X7;
    public int Y7;
    public int Z7;
    public final /* synthetic */ vg8 a8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pf8(vg8 vg8Var, Activity activity, vg8 vg8Var2, uv0 uv0Var) {
        super(activity, vg8Var2, null, true, uv0Var);
        this.a8 = vg8Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void C2(int i, boolean z) {
        super.C2(i, z);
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
        vg8 vg8Var = this.a8;
        if (!vg8Var.p1.f) {
            return super.E1();
        }
        long j = vg8Var.l3;
        messageMinPrice = vg8Var.getMessageMinPrice();
        long max = Math.max(j, messageMinPrice);
        TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
        CharSequence k0 = fc7.k0(textWithEntities, false, false, new TextPaint());
        int length = k0.length();
        int[] iArr = pk7.u1(vg8Var.d2).W3;
        if (length > ((iArr == null || iArr.length <= 2) ? 400 : iArr[2])) {
            NumberTextView numberTextView = this.c0;
            if (numberTextView != null) {
                bm.E3(3.5f, numberTextView, null);
                try {
                    this.c0.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
            }
            return false;
        }
        if (!vg8Var.p0(true)) {
            if (k0 instanceof Spannable) {
                Spannable spannable = (Spannable) k0;
                i = ((bn[]) spannable.getSpans(0, k0.length(), bn.class)).length + ((py3[]) spannable.getSpans(0, k0.length(), py3.class)).length;
            } else {
                i = 0;
            }
            int i2 = (int) max;
            if (i > bn5.b(vg8Var.d2, i2, 2) || k0.length() > bn5.b(vg8Var.d2, i2, 1)) {
                vg8Var.B0();
                return false;
            }
        }
        vg8Var.m0.n(textWithEntities, max);
        this.F0.setText("");
        bm.x1(this);
        vg8Var.l3 = 0L;
        vg8Var.b0(true);
        Q(true);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void F0(Menu menu) {
        zv1.D6(menu, null, false, !this.a8.p1.f, true, true);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean F1(boolean z, int i, int i2, long j, boolean z2) {
        vg8 vg8Var = this.a8;
        if (!pk7.u1(vg8Var.d2).y2()) {
            return super.F1(z, i, i2, j, z2);
        }
        i5.b(vg8Var.d2);
        return false;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void G2(boolean z) {
        vg8 vg8Var = this.a8;
        H2(vg8Var.g1 || vg8Var.h1, z);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void S1(float f, float f2, float f3, boolean z) {
        LinearLayout linearLayout = this.a8.H1;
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
        sx1 sx1Var;
        vg8 vg8Var = this.a8;
        boolean z2 = vg8Var.h2;
        if (!vg8Var.C1.X0()) {
            pf8 pf8Var = vg8Var.C1;
            if ((pf8Var.Z2 || pf8Var.d5 <= 0.0f) && ((sx1Var = this.f1) == null || sx1Var.getVisibility() != 0)) {
                z = false;
                vg8Var.h2 = z;
                if (z2 == z) {
                    if (vg8Var.l1) {
                        qob qobVar = ((hob) vg8Var.r1).d;
                        qobVar.I0 = z;
                        qobVar.U();
                    }
                    invalidate();
                    vg8Var.D0.invalidate();
                    return;
                }
                return;
            }
        }
        z = true;
        vg8Var.h2 = z;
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
        RectF rectF = bm.P;
        float width = getWidth();
        vg8 vg8Var = this.a8;
        rectF.set(0.0f, 0.0f, width + (vg8Var.J1 != null ? this.E * 1.5f : 0.0f), getHeight());
        boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() == 0) {
            if (contains && (textView2 = vg8Var.J1) != null) {
                textView2.setPressed(true);
            }
        } else if (motionEvent.getAction() == 1) {
            TextView textView3 = vg8Var.J1;
            if (textView3 != null) {
                if (contains && textView3.isPressed()) {
                    vg8Var.S0();
                }
                vg8Var.J1.setPressed(false);
            }
        } else if (motionEvent.getAction() == 3 && (textView = vg8Var.J1) != null) {
            textView.setPressed(false);
        }
        TextView textView4 = vg8Var.J1;
        return textView4 != null && textView4.isPressed();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean g2(Runnable runnable) {
        this.a8.X(runnable);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final int getMessagesCount() {
        if (this.a8.p1.f) {
            return 1;
        }
        return super.getMessagesCount();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final long getStarsPrice() {
        long messageMinPrice;
        vg8 vg8Var = this.a8;
        if (!vg8Var.p1.f) {
            return super.getStarsPrice();
        }
        messageMinPrice = vg8Var.getMessageMinPrice();
        return Math.max(messageMinPrice, vg8Var.l3);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void h1(int i, int i2) {
        vg8 vg8Var = this.a8;
        if (vg8Var.C1 != null) {
            this.c4 = true;
            this.Y7 = this.F0.getMeasuredHeight();
            this.Z7 = this.F0.getScrollY();
            invalidate();
            vg8Var.invalidate();
            this.X7 = vg8Var.C1.getBackgroundTop();
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean w() {
        return this.a8.p0(true);
    }
}
