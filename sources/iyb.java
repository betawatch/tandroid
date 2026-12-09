// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class iyb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dzb b;

    public /* synthetic */ iyb(dzb dzbVar, byte b) {
        this.a = b;
        this.b = dzbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dzb dzbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                dzbVar.z0.invalidate();
                dzbVar.y0[1].setVisibility(8);
                dzbVar.e2 = null;
                break;
            case 1:
                dzbVar.D0 = null;
                break;
            case 2:
                if (dzbVar.F0.getTag() == null) {
                    dzbVar.F0.setVisibility(4);
                }
                dzbVar.J0 = null;
                break;
            case 3:
                if (dzbVar.G0.getTag() == null) {
                    dzbVar.G0.setVisibility(4);
                }
                dzbVar.K0 = null;
                break;
            case 4:
                ri1 ri1Var = dzbVar.j2;
                if (ri1Var != null) {
                    if (ri1Var.getParent() != null) {
                        ((ViewGroup) dzbVar.j2.getParent()).removeView(dzbVar.j2);
                    }
                    dzbVar.j2 = null;
                }
                dzbVar.l2 = null;
                super.onAnimationEnd(animator);
                break;
            default:
                if (!dzbVar.r1.b()) {
                    dzbVar.T1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
