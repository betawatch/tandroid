// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class uzb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p0c b;

    public /* synthetic */ uzb(p0c p0cVar, byte b) {
        this.a = b;
        this.b = p0cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p0c p0cVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                p0cVar.z0.invalidate();
                p0cVar.y0[1].setVisibility(8);
                p0cVar.e2 = null;
                break;
            case 1:
                p0cVar.D0 = null;
                break;
            case 2:
                if (p0cVar.F0.getTag() == null) {
                    p0cVar.F0.setVisibility(4);
                }
                p0cVar.J0 = null;
                break;
            case 3:
                if (p0cVar.G0.getTag() == null) {
                    p0cVar.G0.setVisibility(4);
                }
                p0cVar.K0 = null;
                break;
            case 4:
                si1 si1Var = p0cVar.j2;
                if (si1Var != null) {
                    if (si1Var.getParent() != null) {
                        ((ViewGroup) p0cVar.j2.getParent()).removeView(p0cVar.j2);
                    }
                    p0cVar.j2 = null;
                }
                p0cVar.l2 = null;
                super.onAnimationEnd(animator);
                break;
            default:
                if (!p0cVar.r1.a()) {
                    p0cVar.T1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
