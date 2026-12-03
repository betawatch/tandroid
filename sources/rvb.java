// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rvb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mwb b;

    public /* synthetic */ rvb(mwb mwbVar, byte b) {
        this.a = b;
        this.b = mwbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mwb mwbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                mwbVar.z0.invalidate();
                mwbVar.y0[1].setVisibility(8);
                mwbVar.e2 = null;
                break;
            case 1:
                mwbVar.D0 = null;
                break;
            case 2:
                if (mwbVar.F0.getTag() == null) {
                    mwbVar.F0.setVisibility(4);
                }
                mwbVar.J0 = null;
                break;
            case 3:
                if (mwbVar.G0.getTag() == null) {
                    mwbVar.G0.setVisibility(4);
                }
                mwbVar.K0 = null;
                break;
            case 4:
                hi1 hi1Var = mwbVar.j2;
                if (hi1Var != null) {
                    if (hi1Var.getParent() != null) {
                        ((ViewGroup) mwbVar.j2.getParent()).removeView(mwbVar.j2);
                    }
                    mwbVar.j2 = null;
                }
                mwbVar.l2 = null;
                super.onAnimationEnd(animator);
                break;
            default:
                if (!mwbVar.r1.b()) {
                    mwbVar.T1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
