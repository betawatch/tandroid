// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class d9c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y9c b;

    public /* synthetic */ d9c(y9c y9cVar, byte b) {
        this.a = b;
        this.b = y9cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y9c y9cVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                y9cVar.C0.invalidate();
                y9cVar.B0[1].setVisibility(8);
                y9cVar.h2 = null;
                break;
            case 1:
                y9cVar.G0 = null;
                break;
            case 2:
                if (y9cVar.I0.getTag() == null) {
                    y9cVar.I0.setVisibility(4);
                }
                y9cVar.M0 = null;
                break;
            case 3:
                if (y9cVar.J0.getTag() == null) {
                    y9cVar.J0.setVisibility(4);
                }
                y9cVar.N0 = null;
                break;
            case 4:
                ik1 ik1Var = y9cVar.m2;
                if (ik1Var != null) {
                    if (ik1Var.getParent() != null) {
                        ((ViewGroup) y9cVar.m2.getParent()).removeView(y9cVar.m2);
                    }
                    y9cVar.m2 = null;
                }
                y9cVar.o2 = null;
                super.onAnimationEnd(animator);
                break;
            default:
                if (!y9cVar.u1.a()) {
                    y9cVar.W1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
