// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class udb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ seb b;

    public /* synthetic */ udb(seb sebVar, byte b) {
        this.a = b;
        this.b = sebVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        seb sebVar = this.b;
        switch (b) {
            case 0:
                sebVar.k2 = null;
                sebVar.r.setTranslationY(0.0f);
                sebVar.r.b(0.0f);
                break;
            case 1:
                sebVar.n.removeView(sebVar.N0);
                sebVar.N0 = null;
                sebVar.o2 = null;
                sebVar.q2 = null;
                sebVar.d1.M.b(sebVar.g0 != 1);
                break;
            default:
                ceb cebVar = sebVar.E2;
                if (cebVar != null) {
                    if (cebVar.getParent() != null) {
                        ((ViewGroup) sebVar.E2.getParent()).removeView(sebVar.E2);
                    }
                    sebVar.E2 = null;
                }
                sebVar.G2 = null;
                super.onAnimationEnd(animator);
                break;
        }
    }
}
