// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class pkb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nlb b;

    public /* synthetic */ pkb(nlb nlbVar, byte b) {
        this.a = b;
        this.b = nlbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nlb nlbVar = this.b;
        switch (b) {
            case 0:
                nlbVar.k2 = null;
                nlbVar.r.setTranslationY(0.0f);
                nlbVar.r.b(0.0f);
                break;
            case 1:
                nlbVar.n.removeView(nlbVar.N0);
                nlbVar.N0 = null;
                nlbVar.o2 = null;
                nlbVar.q2 = null;
                nlbVar.d1.M.b(nlbVar.g0 != 1);
                break;
            default:
                xkb xkbVar = nlbVar.E2;
                if (xkbVar != null) {
                    if (xkbVar.getParent() != null) {
                        ((ViewGroup) nlbVar.E2.getParent()).removeView(nlbVar.E2);
                    }
                    nlbVar.E2 = null;
                }
                nlbVar.G2 = null;
                super.onAnimationEnd(animator);
                break;
        }
    }
}
