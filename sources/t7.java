// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class t7 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ t7(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 0;
        float f = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                w7 w7Var = (w7) obj;
                w7Var.U = null;
                w7Var.a = f;
                w7Var.invalidate();
                break;
            case 1:
                ai0 ai0Var = (ai0) obj;
                ai0Var.g = f;
                ai0Var.invalidateSelf();
                break;
            case 2:
                dz0 dz0Var = (dz0) obj;
                dz0Var.i = f;
                dz0Var.b.invalidate();
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                chatActivityEnterView.c7 = null;
                chatActivityEnterView.d7 = false;
                if (!chatActivityEnterView.N2) {
                    vy1 vy1Var = chatActivityEnterView.F0;
                    if (vy1Var != null) {
                        vy1Var.setText("");
                        chatActivityEnterView.F0.setAlpha(1.0f);
                    }
                    cp3 cp3Var = chatActivityEnterView.j1;
                    if (cp3Var != null) {
                        cp3Var.o();
                    }
                    chatActivityEnterView.R0.invalidate();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new rn1(this, f, b2));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(j63.g);
                    ofFloat.start();
                    break;
                }
                break;
            case 4:
                lo8 lo8Var = (lo8) obj;
                lo8Var.I.e();
                lo8Var.b = f;
                if (f <= 0.0f) {
                    lo8Var.H = -1;
                }
                lo8Var.c(true);
                lo8Var.f = false;
                if (lo8Var.Q != null && Math.abs(f - 1.0f) < 0.01f) {
                    lo8Var.Q.run();
                    break;
                }
                break;
            case 5:
                b19 b19Var = (b19) obj;
                kxc kxcVar = b19Var.r;
                kxcVar.getClass();
                kxcVar.setLayerType(0, null);
                if (f != 0.0f) {
                    if (!b19Var.S) {
                        ValueAnimator valueAnimator = b19Var.Q;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(b19Var.R, 1.0f);
                        b19Var.Q = ofFloat2;
                        ofFloat2.setDuration(320L);
                        b19Var.Q.setInterpolator(j63.g);
                        b19Var.Q.addUpdateListener(new w09(b19Var, b3));
                        b19Var.Q.start();
                        break;
                    }
                } else {
                    b19Var.b();
                    break;
                }
                break;
            case 6:
                m89 m89Var = (m89) obj;
                m89Var.G = f;
                m89Var.invalidate();
                break;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                tsa tsaVar = (tsa) obj;
                tsaVar.w = f;
                colorMatrix.setSaturation(f);
                if (wtb.I.o()) {
                    ol.h(colorMatrix, (1.0f - tsaVar.w) * (-0.3f));
                }
                tsaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            default:
                xwc xwcVar = (xwc) obj;
                if (xwcVar.s0 == animator) {
                    xwcVar.s0 = null;
                    xwcVar.S0(f);
                    xwcVar.x0.l(false);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                lo8 lo8Var = (lo8) this.c;
                lo8Var.f = true;
                lo8Var.c = this.b;
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
