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
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class d88 extends ChatActivityEnterView {
    public ValueAnimator A9;
    public int B9;
    public int C9;
    public int D9;
    public final /* synthetic */ f98 E9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d88(f98 f98Var, Activity activity, f98 f98Var2, rv0 rv0Var) {
        super(activity, f98Var2, null, true, rv0Var);
        this.E9 = f98Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C3() {
        boolean z;
        fw1 fw1Var;
        f98 f98Var = this.E9;
        boolean z2 = f98Var.k2;
        if (!f98Var.F1.d1()) {
            d88 d88Var = f98Var.F1;
            if ((d88Var.c3 || d88Var.g5 <= 0.0f) && ((fw1Var = this.i1) == null || fw1Var.getVisibility() != 0)) {
                z = false;
                f98Var.k2 = z;
                if (z2 == z) {
                    if (f98Var.o1) {
                        v9b v9bVar = ((n9b) f98Var.u1).d;
                        v9bVar.L0 = z;
                        v9bVar.U();
                    }
                    invalidate();
                    f98Var.G0.invalidate();
                    return;
                }
                return;
            }
        }
        z = true;
        f98Var.k2 = z;
        if (z2 == z) {
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void H0(Menu menu) {
        ku1.M6(menu, null, false, !this.E9.s1.f, true, true);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean L1() {
        long messageMinPrice;
        int i;
        if (this.s2.getAlpha() < 0.5f) {
            v1();
            return false;
        }
        f98 f98Var = this.E9;
        if (!f98Var.s1.f) {
            return super.L1();
        }
        long j = f98Var.o3;
        messageMinPrice = f98Var.getMessageMinPrice();
        long max = Math.max(j, messageMinPrice);
        h1d textWithEntities = getTextWithEntities();
        CharSequence k0 = n57.k0(textWithEntities, false, false, new TextPaint());
        int length = k0.length();
        int[] iArr = rd7.w1(f98Var.g2).Z3;
        if (length > ((iArr == null || iArr.length <= 2) ? 400 : iArr[2])) {
            NumberTextView numberTextView = this.f0;
            if (numberTextView != null) {
                pm.F3(3.5f, numberTextView, null);
                try {
                    this.f0.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
            }
            return false;
        }
        if (!f98Var.p0(true)) {
            if (k0 instanceof Spannable) {
                Spannable spannable = (Spannable) k0;
                i = ((pn[]) spannable.getSpans(0, k0.length(), pn.class)).length + ((iw3[]) spannable.getSpans(0, k0.length(), iw3.class)).length;
            } else {
                i = 0;
            }
            int i2 = (int) max;
            if (i > czh.b(f98Var.g2, i2, 2) || k0.length() > czh.b(f98Var.g2, i2, 1)) {
                f98Var.B0();
                return false;
            }
        }
        f98Var.p0.n(textWithEntities, max);
        this.I0.setText("");
        pm.x1(this);
        f98Var.o3 = 0L;
        f98Var.b0(true);
        Q(true);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void L2(int i, boolean z) {
        super.L2(i, z);
        C3();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean M1(boolean z, int i, int i2, long j, boolean z2) {
        f98 f98Var = this.E9;
        if (!rd7.w1(f98Var.g2).B2()) {
            return super.M1(z, i, i2, j, z2);
        }
        kzg.b(f98Var.g2);
        return false;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void Q2(boolean z) {
        f98 f98Var = this.E9;
        R2(f98Var.j1 || f98Var.k1, z);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void Z1(float f, float f2, float f3, boolean z) {
        LinearLayout linearLayout = this.E9.K1;
        if (linearLayout != null) {
            linearLayout.setTranslationX((1.0f - f3) * f);
        }
        super.Z1(f, f2, f3, z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        TextView textView;
        TextView textView2;
        if (isEnabled()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        RectF rectF = pm.P;
        float width = getWidth();
        f98 f98Var = this.E9;
        rectF.set(0.0f, 0.0f, width + (f98Var.M1 != null ? this.H * 1.5f : 0.0f), getHeight());
        boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() == 0) {
            if (contains && (textView2 = f98Var.M1) != null) {
                textView2.setPressed(true);
            }
        } else if (motionEvent.getAction() == 1) {
            TextView textView3 = f98Var.M1;
            if (textView3 != null) {
                if (contains && textView3.isPressed()) {
                    f98Var.S0();
                }
                f98Var.M1.setPressed(false);
            }
        } else if (motionEvent.getAction() == 3 && (textView = f98Var.M1) != null) {
            textView.setPressed(false);
        }
        TextView textView4 = f98Var.M1;
        return textView4 != null && textView4.isPressed();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void e1() {
        C3();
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
        f98 f98Var = this.E9;
        if (!f98Var.s1.f) {
            return super.getStarsPrice();
        }
        messageMinPrice = f98Var.getMessageMinPrice();
        return Math.max(messageMinPrice, f98Var.o3);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean n2(Runnable runnable) {
        this.E9.X(runnable);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void o1(int i, int i2) {
        f98 f98Var = this.E9;
        if (f98Var.F1 != null) {
            this.f4 = true;
            this.C9 = this.I0.getMeasuredHeight();
            this.D9 = this.I0.getScrollY();
            invalidate();
            f98Var.invalidate();
            this.B9 = f98Var.F1.getBackgroundTop();
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean x() {
        return this.E9.p0(true);
    }
}
