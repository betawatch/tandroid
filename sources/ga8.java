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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class ga8 extends ChatActivityEnterView {
    public ValueAnimator Z7;
    public int a8;
    public int b8;
    public int c8;
    public final /* synthetic */ ob8 d8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga8(ob8 ob8Var, Activity activity, ob8 ob8Var2, ov0 ov0Var) {
        super(activity, ob8Var2, null, true, ov0Var);
        this.d8 = ob8Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void C2(int i, boolean z) {
        super.C2(i, z);
        V2();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean D1() {
        long messageMinPrice;
        int i;
        if (this.p2.getAlpha() < 0.5f) {
            n1();
            return false;
        }
        ob8 ob8Var = this.d8;
        if (!ob8Var.I1.f) {
            return super.D1();
        }
        long j = ob8Var.E3;
        messageMinPrice = ob8Var.getMessageMinPrice();
        long max = Math.max(j, messageMinPrice);
        TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
        CharSequence j0 = u87.j0(textWithEntities, false, false, new TextPaint());
        int length = j0.length();
        int[] iArr = ah7.s1(ob8Var.w2).W3;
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
        if (!ob8Var.x0(true)) {
            if (j0 instanceof Spannable) {
                Spannable spannable = (Spannable) j0;
                i = ((pm[]) spannable.getSpans(0, j0.length(), pm.class)).length + ((qx3[]) spannable.getSpans(0, j0.length(), qx3.class)).length;
            } else {
                i = 0;
            }
            int i2 = (int) max;
            if (i > zj5.b(ob8Var.w2, i2, 2) || j0.length() > zj5.b(ob8Var.w2, i2, 1)) {
                ob8Var.J0();
                return false;
            }
        }
        ob8Var.F0.n(textWithEntities, max);
        this.F0.setText("");
        pl.v1(this);
        ob8Var.E3 = 0L;
        ob8Var.j0(true);
        Q(true);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void E0(Menu menu) {
        cw1.E6(menu, null, false, !this.d8.I1.f, true, true);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean E1(boolean z, int i, int i2, long j, boolean z2) {
        ob8 ob8Var = this.d8;
        if (!ah7.s1(ob8Var.w2).x2()) {
            return super.E1(z, i, i2, j, z2);
        }
        i5.b(ob8Var.w2);
        return false;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void G2(boolean z) {
        ob8 ob8Var = this.d8;
        H2(ob8Var.z1 || ob8Var.A1, z);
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
    public final void V2() {
        boolean z;
        ux1 ux1Var;
        ob8 ob8Var = this.d8;
        boolean z2 = ob8Var.A2;
        if (!ob8Var.V1.W0()) {
            ga8 ga8Var = ob8Var.V1;
            if ((ga8Var.Z2 || ga8Var.d5 <= 0.0f) && ((ux1Var = this.f1) == null || ux1Var.getVisibility() != 0)) {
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
    public final void X0() {
        V2();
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
    public final boolean f2(Runnable runnable) {
        this.d8.f0(runnable);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void g1(int i, int i2) {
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
    public final boolean v() {
        return this.d8.x0(true);
    }
}
