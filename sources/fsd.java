// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fsd extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ atd b;

    public /* synthetic */ fsd(atd atdVar, byte b) {
        this.a = b;
        this.b = atdVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        atd atdVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                atdVar.C0.invalidate();
                atdVar.B0[1].setVisibility(8);
                atdVar.h2 = null;
                break;
            case 1:
                atdVar.G0 = null;
                break;
            case 2:
                if (atdVar.I0.getTag() == null) {
                    atdVar.I0.setVisibility(4);
                }
                atdVar.M0 = null;
                break;
            case 3:
                if (atdVar.J0.getTag() == null) {
                    atdVar.J0.setVisibility(4);
                }
                atdVar.N0 = null;
                break;
            case 4:
                dk1 dk1Var = atdVar.m2;
                if (dk1Var != null) {
                    if (dk1Var.getParent() != null) {
                        ((ViewGroup) atdVar.m2.getParent()).removeView(atdVar.m2);
                    }
                    atdVar.m2 = null;
                }
                atdVar.o2 = null;
                super.onAnimationEnd(animator);
                break;
            default:
                if (!atdVar.u1.a()) {
                    atdVar.W1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
