// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
        byte b2 = 1;
        byte b3 = 2;
        float f = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                w7 w7Var = (w7) obj;
                w7Var.a0 = null;
                w7Var.a = f;
                w7Var.invalidate();
                break;
            case 1:
                cj0 cj0Var = (cj0) obj;
                cj0Var.g = f;
                cj0Var.invalidateSelf();
                break;
            case 2:
                wz0 wz0Var = (wz0) obj;
                wz0Var.i = f;
                wz0Var.b.invalidate();
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                chatActivityEnterView.b7 = null;
                chatActivityEnterView.c7 = false;
                if (!chatActivityEnterView.Q2) {
                    vy1 vy1Var = chatActivityEnterView.I0;
                    if (vy1Var != null) {
                        vy1Var.setText("");
                        chatActivityEnterView.I0.setAlpha(1.0f);
                    }
                    nq3 nq3Var = chatActivityEnterView.m1;
                    if (nq3Var != null) {
                        nq3Var.m();
                    }
                    chatActivityEnterView.U0.invalidate();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new bo1(this, f, b3));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(i63.g);
                    ofFloat.start();
                    break;
                }
                break;
            case 4:
                lt8 lt8Var = (lt8) obj;
                lt8Var.L.e();
                lt8Var.b = f;
                if (f <= 0.0f) {
                    lt8Var.K = -1;
                }
                lt8Var.c(true);
                lt8Var.f = false;
                if (lt8Var.T != null && Math.abs(f - 1.0f) < 0.01f) {
                    lt8Var.T.run();
                    break;
                }
                break;
            case 5:
                b69 b69Var = (b69) obj;
                isf isfVar = b69Var.r;
                isfVar.getClass();
                isfVar.setLayerType(0, null);
                if (f != 0.0f) {
                    if (!b69Var.V) {
                        ValueAnimator valueAnimator = b69Var.T;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(b69Var.U, 1.0f);
                        b69Var.T = ofFloat2;
                        ofFloat2.setDuration(320L);
                        b69Var.T.setInterpolator(i63.g);
                        b69Var.T.addUpdateListener(new v59(b69Var, b2));
                        b69Var.T.start();
                        break;
                    }
                } else {
                    b69Var.b();
                    break;
                }
                break;
            case 6:
                ld9 ld9Var = (ld9) obj;
                ld9Var.J = f;
                ld9Var.invalidate();
                break;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                zwa zwaVar = (zwa) obj;
                zwaVar.w = f;
                colorMatrix.setSaturation(f);
                if (yle.I.o()) {
                    nm.h(colorMatrix, (1.0f - zwaVar.w) * (-0.3f));
                }
                zwaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            default:
                wrf wrfVar = (wrf) obj;
                if (wrfVar.v0 == animator) {
                    wrfVar.v0 = null;
                    wrfVar.c1(f);
                    wrfVar.A0.n(false);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                lt8 lt8Var = (lt8) this.c;
                lt8Var.f = true;
                lt8Var.c = this.b;
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
