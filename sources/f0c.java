// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class f0c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a1c b;

    public /* synthetic */ f0c(a1c a1cVar, byte b) {
        this.a = b;
        this.b = a1cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a1c a1cVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                a1cVar.z0.invalidate();
                a1cVar.y0[1].setVisibility(8);
                a1cVar.e2 = null;
                break;
            case 1:
                a1cVar.D0 = null;
                break;
            case 2:
                if (a1cVar.F0.getTag() == null) {
                    a1cVar.F0.setVisibility(4);
                }
                a1cVar.J0 = null;
                break;
            case 3:
                if (a1cVar.G0.getTag() == null) {
                    a1cVar.G0.setVisibility(4);
                }
                a1cVar.K0 = null;
                break;
            case 4:
                si1 si1Var = a1cVar.j2;
                if (si1Var != null) {
                    if (si1Var.getParent() != null) {
                        ((ViewGroup) a1cVar.j2.getParent()).removeView(a1cVar.j2);
                    }
                    a1cVar.j2 = null;
                }
                a1cVar.l2 = null;
                super.onAnimationEnd(animator);
                break;
            default:
                if (!a1cVar.r1.a()) {
                    a1cVar.T1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
