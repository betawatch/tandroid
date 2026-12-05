// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class dib extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bjb b;

    public /* synthetic */ dib(bjb bjbVar, byte b) {
        this.a = b;
        this.b = bjbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bjb bjbVar = this.b;
        switch (b) {
            case 0:
                bjbVar.k2 = null;
                bjbVar.r.setTranslationY(0.0f);
                bjbVar.r.b(0.0f);
                break;
            case 1:
                bjbVar.n.removeView(bjbVar.N0);
                bjbVar.N0 = null;
                bjbVar.o2 = null;
                bjbVar.q2 = null;
                bjbVar.d1.M.b(bjbVar.g0 != 1);
                break;
            default:
                lib libVar = bjbVar.E2;
                if (libVar != null) {
                    if (libVar.getParent() != null) {
                        ((ViewGroup) bjbVar.E2.getParent()).removeView(bjbVar.E2);
                    }
                    bjbVar.E2 = null;
                }
                bjbVar.G2 = null;
                super.onAnimationEnd(animator);
                break;
        }
    }
}
