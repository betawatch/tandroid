// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class otb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nub b;

    public /* synthetic */ otb(nub nubVar, byte b) {
        this.a = b;
        this.b = nubVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nub nubVar = this.b;
        switch (b) {
            case 0:
                nubVar.n2 = null;
                nubVar.r.setTranslationY(0.0f);
                nubVar.r.b(0.0f);
                break;
            case 1:
                nubVar.n.removeView(nubVar.Q0);
                nubVar.Q0 = null;
                nubVar.r2 = null;
                nubVar.t2 = null;
                nubVar.g1.P.b(nubVar.j0 != 1);
                break;
            default:
                xtb xtbVar = nubVar.H2;
                if (xtbVar != null) {
                    if (xtbVar.getParent() != null) {
                        ((ViewGroup) nubVar.H2.getParent()).removeView(nubVar.H2);
                    }
                    nubVar.H2 = null;
                }
                nubVar.J2 = null;
                super.onAnimationEnd(animator);
                break;
        }
    }
}
