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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class ga8 extends ChatActivityEnterView {
    public ValueAnimator Z7;
    public int a8;
    public int b8;
    public int c8;
    public final /* synthetic */ ob8 d8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga8(ob8 ob8Var, Activity activity, ob8 ob8Var2, nv0 nv0Var) {
        super(activity, ob8Var2, null, true, nv0Var);
        this.d8 = ob8Var;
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
        ob8 ob8Var = this.d8;
        if (!ob8Var.I1.f) {
            return super.E1();
        }
        long j = ob8Var.E3;
        messageMinPrice = ob8Var.getMessageMinPrice();
        long max = Math.max(j, messageMinPrice);
        TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
        CharSequence j0 = t87.j0(textWithEntities, false, false, new TextPaint());
        int length = j0.length();
        int[] iArr = zg7.s1(ob8Var.w2).U3;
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
        if (!ob8Var.x0(true)) {
            if (j0 instanceof Spannable) {
                Spannable spannable = (Spannable) j0;
                i = ((om[]) spannable.getSpans(0, j0.length(), om.class)).length + ((px3[]) spannable.getSpans(0, j0.length(), px3.class)).length;
            } else {
                i = 0;
            }
            int i2 = (int) max;
            if (i > yj5.b(ob8Var.w2, i2, 2) || j0.length() > yj5.b(ob8Var.w2, i2, 1)) {
                ob8Var.J0();
                return false;
            }
        }
        ob8Var.F0.n(textWithEntities, max);
        this.F0.setText("");
        ol.u1(this);
        ob8Var.E3 = 0L;
        ob8Var.j0(true);
        Q(true);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void F0(Menu menu) {
        bw1.E6(menu, null, false, !this.d8.I1.f, true, true);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean F1(boolean z, int i, int i2, long j, boolean z2) {
        ob8 ob8Var = this.d8;
        if (!zg7.s1(ob8Var.w2).w2()) {
            return super.F1(z, i, i2, j, z2);
        }
        i5.b(ob8Var.w2);
        return false;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void H2(boolean z) {
        ob8 ob8Var = this.d8;
        I2(ob8Var.z1 || ob8Var.A1, z);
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
        ob8 ob8Var = this.d8;
        boolean z2 = ob8Var.A2;
        if (!ob8Var.V1.X0()) {
            ga8 ga8Var = ob8Var.V1;
            if ((ga8Var.Z2 || ga8Var.d5 <= 0.0f) && ((tx1Var = this.f1) == null || tx1Var.getVisibility() != 0)) {
                z = false;
                ob8Var.A2 = z;
                if (z2 == z) {
                    if (ob8Var.E1) {
                        hib hibVar = ((yhb) ob8Var.K1).d;
                        hibVar.I0 = z;
                        hibVar.U();
                    }
                    invalidate();
                    ob8Var.W0.invalidate();
                    return;
                }
                return;
            }
        }
        z = true;
        ob8Var.A2 = z;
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
        ob8 ob8Var = this.d8;
        rectF.set(0.0f, 0.0f, width + (ob8Var.c2 != null ? this.E * 1.5f : 0.0f), getHeight());
        boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() == 0) {
            if (contains && (textView2 = ob8Var.c2) != null) {
                textView2.setPressed(true);
            }
        } else if (motionEvent.getAction() == 1) {
            TextView textView3 = ob8Var.c2;
            if (textView3 != null) {
                if (contains && textView3.isPressed()) {
                    ob8Var.a1();
                }
                ob8Var.c2.setPressed(false);
            }
        } else if (motionEvent.getAction() == 3 && (textView = ob8Var.c2) != null) {
            textView.setPressed(false);
        }
        TextView textView4 = ob8Var.c2;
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
        ob8 ob8Var = this.d8;
        if (!ob8Var.I1.f) {
            return super.getStarsPrice();
        }
        messageMinPrice = ob8Var.getMessageMinPrice();
        return Math.max(messageMinPrice, ob8Var.E3);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void h1(int i, int i2) {
        ob8 ob8Var = this.d8;
        if (ob8Var.V1 != null) {
            this.c4 = true;
            this.b8 = this.F0.getMeasuredHeight();
            this.c8 = this.F0.getScrollY();
            invalidate();
            ob8Var.invalidate();
            this.a8 = ob8Var.V1.getBackgroundTop();
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean v() {
        return this.d8.x0(true);
    }
}
