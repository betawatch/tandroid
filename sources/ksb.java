// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ksb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ftb b;

    public /* synthetic */ ksb(ftb ftbVar, byte b) {
        this.a = b;
        this.b = ftbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ftb ftbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ftbVar.z0.invalidate();
                ftbVar.y0[1].setVisibility(8);
                ftbVar.e2 = null;
                break;
            case 1:
                ftbVar.D0 = null;
                break;
            case 2:
                if (ftbVar.F0.getTag() == null) {
                    ftbVar.F0.setVisibility(4);
                }
                ftbVar.J0 = null;
                break;
            case 3:
                if (ftbVar.G0.getTag() == null) {
                    ftbVar.G0.setVisibility(4);
                }
                ftbVar.K0 = null;
                break;
            case 4:
                ih1 ih1Var = ftbVar.j2;
                if (ih1Var != null) {
                    if (ih1Var.getParent() != null) {
                        ((ViewGroup) ftbVar.j2.getParent()).removeView(ftbVar.j2);
                    }
                    ftbVar.j2 = null;
                }
                ftbVar.l2 = null;
                super.onAnimationEnd(animator);
                break;
            default:
                if (!ftbVar.r1.a()) {
                    ftbVar.T1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
