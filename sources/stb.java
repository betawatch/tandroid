// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class stb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nub b;

    public /* synthetic */ stb(nub nubVar, byte b) {
        this.a = b;
        this.b = nubVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nub nubVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                nubVar.z0.invalidate();
                nubVar.y0[1].setVisibility(8);
                nubVar.e2 = null;
                break;
            case 1:
                nubVar.D0 = null;
                break;
            case 2:
                if (nubVar.F0.getTag() == null) {
                    nubVar.F0.setVisibility(4);
                }
                nubVar.J0 = null;
                break;
            case 3:
                if (nubVar.G0.getTag() == null) {
                    nubVar.G0.setVisibility(4);
                }
                nubVar.K0 = null;
                break;
            case 4:
                ih1 ih1Var = nubVar.j2;
                if (ih1Var != null) {
                    if (ih1Var.getParent() != null) {
                        ((ViewGroup) nubVar.j2.getParent()).removeView(nubVar.j2);
                    }
                    nubVar.j2 = null;
                }
                nubVar.l2 = null;
                super.onAnimationEnd(animator);
                break;
            default:
                if (!nubVar.r1.a()) {
                    nubVar.T1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
