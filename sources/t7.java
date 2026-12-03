// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
                bi0 bi0Var = (bi0) obj;
                bi0Var.g = f;
                bi0Var.invalidateSelf();
                break;
            case 2:
                ez0 ez0Var = (ez0) obj;
                ez0Var.i = f;
                ez0Var.b.invalidate();
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                chatActivityEnterView.c7 = null;
                chatActivityEnterView.d7 = false;
                if (!chatActivityEnterView.N2) {
                    wy1 wy1Var = chatActivityEnterView.F0;
                    if (wy1Var != null) {
                        wy1Var.setText("");
                        chatActivityEnterView.F0.setAlpha(1.0f);
                    }
                    dp3 dp3Var = chatActivityEnterView.j1;
                    if (dp3Var != null) {
                        dp3Var.o();
                    }
                    chatActivityEnterView.R0.invalidate();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new sn1(this, f, b2));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(k63.g);
                    ofFloat.start();
                    break;
                }
                break;
            case 4:
                mo8 mo8Var = (mo8) obj;
                mo8Var.I.e();
                mo8Var.b = f;
                if (f <= 0.0f) {
                    mo8Var.H = -1;
                }
                mo8Var.c(true);
                mo8Var.f = false;
                if (mo8Var.Q != null && Math.abs(f - 1.0f) < 0.01f) {
                    mo8Var.Q.run();
                    break;
                }
                break;
            case 5:
                c19 c19Var = (c19) obj;
                lxc lxcVar = c19Var.r;
                lxcVar.getClass();
                lxcVar.setLayerType(0, null);
                if (f != 0.0f) {
                    if (!c19Var.S) {
                        ValueAnimator valueAnimator = c19Var.Q;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(c19Var.R, 1.0f);
                        c19Var.Q = ofFloat2;
                        ofFloat2.setDuration(320L);
                        c19Var.Q.setInterpolator(k63.g);
                        c19Var.Q.addUpdateListener(new x09(c19Var, b3));
                        c19Var.Q.start();
                        break;
                    }
                } else {
                    c19Var.b();
                    break;
                }
                break;
            case 6:
                n89 n89Var = (n89) obj;
                n89Var.G = f;
                n89Var.invalidate();
                break;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                usa usaVar = (usa) obj;
                usaVar.w = f;
                colorMatrix.setSaturation(f);
                if (wtb.I.o()) {
                    pl.h(colorMatrix, (1.0f - usaVar.w) * (-0.3f));
                }
                usaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            default:
                ywc ywcVar = (ywc) obj;
                if (ywcVar.s0 == animator) {
                    ywcVar.s0 = null;
                    ywcVar.S0(f);
                    ywcVar.x0.l(false);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                mo8 mo8Var = (mo8) this.c;
                mo8Var.f = true;
                mo8Var.c = this.b;
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
