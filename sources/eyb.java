// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class eyb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zyb b;

    public /* synthetic */ eyb(zyb zybVar, byte b) {
        this.a = b;
        this.b = zybVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zyb zybVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                zybVar.z0.invalidate();
                zybVar.y0[1].setVisibility(8);
                zybVar.e2 = null;
                break;
            case 1:
                zybVar.D0 = null;
                break;
            case 2:
                if (zybVar.F0.getTag() == null) {
                    zybVar.F0.setVisibility(4);
                }
                zybVar.J0 = null;
                break;
            case 3:
                if (zybVar.G0.getTag() == null) {
                    zybVar.G0.setVisibility(4);
                }
                zybVar.K0 = null;
                break;
            case 4:
                pi1 pi1Var = zybVar.j2;
                if (pi1Var != null) {
                    if (pi1Var.getParent() != null) {
                        ((ViewGroup) zybVar.j2.getParent()).removeView(zybVar.j2);
                    }
                    zybVar.j2 = null;
                }
                zybVar.l2 = null;
                super.onAnimationEnd(animator);
                break;
            default:
                if (!zybVar.r1.b()) {
                    zybVar.T1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
