// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ukb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rlb b;

    public /* synthetic */ ukb(rlb rlbVar, byte b) {
        this.a = b;
        this.b = rlbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rlb rlbVar = this.b;
        switch (b) {
            case 0:
                rlbVar.n2 = null;
                rlbVar.r.setTranslationY(0.0f);
                rlbVar.r.b(0.0f);
                break;
            case 1:
                rlbVar.n.removeView(rlbVar.Q0);
                rlbVar.Q0 = null;
                rlbVar.r2 = null;
                rlbVar.t2 = null;
                rlbVar.g1.P.b(rlbVar.j0 != 1);
                break;
            default:
                clb clbVar = rlbVar.H2;
                if (clbVar != null) {
                    if (clbVar.getParent() != null) {
                        ((ViewGroup) rlbVar.H2.getParent()).removeView(rlbVar.H2);
                    }
                    rlbVar.H2 = null;
                }
                rlbVar.J2 = null;
                super.onAnimationEnd(animator);
                break;
        }
    }
}
