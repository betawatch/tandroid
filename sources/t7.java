// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
                nh0 nh0Var = (nh0) obj;
                nh0Var.g = f;
                nh0Var.invalidateSelf();
                break;
            case 2:
                ry0 ry0Var = (ry0) obj;
                ry0Var.i = f;
                ry0Var.b.invalidate();
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                chatActivityEnterView.b7 = null;
                chatActivityEnterView.c7 = false;
                if (!chatActivityEnterView.N2) {
                    iy1 iy1Var = chatActivityEnterView.F0;
                    if (iy1Var != null) {
                        iy1Var.setText("");
                        chatActivityEnterView.F0.setAlpha(1.0f);
                    }
                    ho3 ho3Var = chatActivityEnterView.j1;
                    if (ho3Var != null) {
                        ho3Var.o();
                    }
                    chatActivityEnterView.R0.invalidate();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new en1(this, f, b2));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(q53.g);
                    ofFloat.start();
                    break;
                }
                break;
            case 4:
                xn8 xn8Var = (xn8) obj;
                xn8Var.I.e();
                xn8Var.b = f;
                if (f <= 0.0f) {
                    xn8Var.H = -1;
                }
                xn8Var.c(true);
                xn8Var.f = false;
                if (xn8Var.Q != null && Math.abs(f - 1.0f) < 0.01f) {
                    xn8Var.Q.run();
                    break;
                }
                break;
            case 5:
                l09 l09Var = (l09) obj;
                pwc pwcVar = l09Var.r;
                pwcVar.getClass();
                pwcVar.setLayerType(0, null);
                if (f != 0.0f) {
                    if (!l09Var.S) {
                        ValueAnimator valueAnimator = l09Var.Q;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(l09Var.R, 1.0f);
                        l09Var.Q = ofFloat2;
                        ofFloat2.setDuration(320L);
                        l09Var.Q.setInterpolator(q53.g);
                        l09Var.Q.addUpdateListener(new g09(l09Var, b3));
                        l09Var.Q.start();
                        break;
                    }
                } else {
                    l09Var.b();
                    break;
                }
                break;
            case 6:
                v79 v79Var = (v79) obj;
                v79Var.G = f;
                v79Var.invalidate();
                break;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                bsa bsaVar = (bsa) obj;
                bsaVar.w = f;
                colorMatrix.setSaturation(f);
                if (etb.I.o()) {
                    gl.h(colorMatrix, (1.0f - bsaVar.w) * (-0.3f));
                }
                bsaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            default:
                dwc dwcVar = (dwc) obj;
                if (dwcVar.s0 == animator) {
                    dwcVar.s0 = null;
                    dwcVar.S0(f);
                    dwcVar.x0.l(false);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                xn8 xn8Var = (xn8) this.c;
                xn8Var.f = true;
                xn8Var.c = this.b;
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
