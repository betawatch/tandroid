// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
                di0 di0Var = (di0) obj;
                di0Var.g = f;
                di0Var.invalidateSelf();
                break;
            case 2:
                fz0 fz0Var = (fz0) obj;
                fz0Var.i = f;
                fz0Var.b.invalidate();
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                chatActivityEnterView.b7 = null;
                chatActivityEnterView.c7 = false;
                if (!chatActivityEnterView.N2) {
                    ty1 ty1Var = chatActivityEnterView.F0;
                    if (ty1Var != null) {
                        ty1Var.setText("");
                        chatActivityEnterView.F0.setAlpha(1.0f);
                    }
                    io3 io3Var = chatActivityEnterView.j1;
                    if (io3Var != null) {
                        io3Var.o();
                    }
                    chatActivityEnterView.R0.invalidate();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new qn1(this, f, b2));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(r53.g);
                    ofFloat.start();
                    break;
                }
                break;
            case 4:
                rl8 rl8Var = (rl8) obj;
                rl8Var.I.e();
                rl8Var.b = f;
                if (f <= 0.0f) {
                    rl8Var.H = -1;
                }
                rl8Var.c(true);
                rl8Var.f = false;
                if (rl8Var.Q != null && Math.abs(f - 1.0f) < 0.01f) {
                    rl8Var.Q.run();
                    break;
                }
                break;
            case 5:
                hy8 hy8Var = (hy8) obj;
                kuc kucVar = hy8Var.r;
                kucVar.getClass();
                kucVar.setLayerType(0, null);
                if (f != 0.0f) {
                    if (!hy8Var.S) {
                        ValueAnimator valueAnimator = hy8Var.Q;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(hy8Var.R, 1.0f);
                        hy8Var.Q = ofFloat2;
                        ofFloat2.setDuration(320L);
                        hy8Var.Q.setInterpolator(r53.g);
                        hy8Var.Q.addUpdateListener(new cy8(hy8Var, b3));
                        hy8Var.Q.start();
                        break;
                    }
                } else {
                    hy8Var.b();
                    break;
                }
                break;
            case 6:
                t59 t59Var = (t59) obj;
                t59Var.G = f;
                t59Var.invalidate();
                break;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                xpa xpaVar = (xpa) obj;
                xpaVar.w = f;
                colorMatrix.setSaturation(f);
                if (brb.I.o()) {
                    hm.h(colorMatrix, (1.0f - xpaVar.w) * (-0.3f));
                }
                xpaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            default:
                ytc ytcVar = (ytc) obj;
                if (ytcVar.n0 == animator) {
                    ytcVar.n0 = null;
                    ytcVar.P0(f);
                    ytcVar.s0.m(false);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                rl8 rl8Var = (rl8) this.c;
                rl8Var.f = true;
                rl8Var.c = this.b;
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
