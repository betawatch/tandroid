// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class u7 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ u7(Object obj, float f, byte b) {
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
                x7 x7Var = (x7) obj;
                x7Var.U = null;
                x7Var.a = f;
                x7Var.invalidate();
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
                    vy1 vy1Var = chatActivityEnterView.F0;
                    if (vy1Var != null) {
                        vy1Var.setText("");
                        chatActivityEnterView.F0.setAlpha(1.0f);
                    }
                    dp3 dp3Var = chatActivityEnterView.j1;
                    if (dp3Var != null) {
                        dp3Var.o();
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
                up8 up8Var = (up8) obj;
                up8Var.I.e();
                up8Var.b = f;
                if (f <= 0.0f) {
                    up8Var.H = -1;
                }
                up8Var.c(true);
                up8Var.f = false;
                if (up8Var.Q != null && Math.abs(f - 1.0f) < 0.01f) {
                    up8Var.Q.run();
                    break;
                }
                break;
            case 5:
                j29 j29Var = (j29) obj;
                czc czcVar = j29Var.r;
                czcVar.getClass();
                czcVar.setLayerType(0, null);
                if (f != 0.0f) {
                    if (!j29Var.S) {
                        ValueAnimator valueAnimator = j29Var.Q;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(j29Var.R, 1.0f);
                        j29Var.Q = ofFloat2;
                        ofFloat2.setDuration(320L);
                        j29Var.Q.setInterpolator(j63.g);
                        j29Var.Q.addUpdateListener(new e29(j29Var, b3));
                        j29Var.Q.start();
                        break;
                    }
                } else {
                    j29Var.b();
                    break;
                }
                break;
            case 6:
                w99 w99Var = (w99) obj;
                w99Var.G = f;
                w99Var.invalidate();
                break;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                gua guaVar = (gua) obj;
                guaVar.w = f;
                colorMatrix.setSaturation(f);
                if (lvb.I.o()) {
                    pl.h(colorMatrix, (1.0f - guaVar.w) * (-0.3f));
                }
                guaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            default:
                pyc pycVar = (pyc) obj;
                if (pycVar.s0 == animator) {
                    pycVar.s0 = null;
                    pycVar.S0(f);
                    pycVar.x0.l(false);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                up8 up8Var = (up8) this.c;
                up8Var.f = true;
                up8Var.c = this.b;
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
