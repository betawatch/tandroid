// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mac extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hbc b;

    public /* synthetic */ mac(hbc hbcVar, byte b) {
        this.a = b;
        this.b = hbcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hbc hbcVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                hbcVar.C0.invalidate();
                hbcVar.B0[1].setVisibility(8);
                hbcVar.h2 = null;
                break;
            case 1:
                hbcVar.G0 = null;
                break;
            case 2:
                if (hbcVar.I0.getTag() == null) {
                    hbcVar.I0.setVisibility(4);
                }
                hbcVar.M0 = null;
                break;
            case 3:
                if (hbcVar.J0.getTag() == null) {
                    hbcVar.J0.setVisibility(4);
                }
                hbcVar.N0 = null;
                break;
            case 4:
                kk1 kk1Var = hbcVar.m2;
                if (kk1Var != null) {
                    if (kk1Var.getParent() != null) {
                        ((ViewGroup) hbcVar.m2.getParent()).removeView(hbcVar.m2);
                    }
                    hbcVar.m2 = null;
                }
                hbcVar.o2 = null;
                super.onAnimationEnd(animator);
                break;
            default:
                if (!hbcVar.u1.a()) {
                    hbcVar.W1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
