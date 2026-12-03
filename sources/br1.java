// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class br1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw1 b;

    public /* synthetic */ br1(cw1 cw1Var, byte b) {
        this.a = b;
        this.b = cw1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        xr1 xr1Var;
        byte b = this.a;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                r rVar = cw1Var.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(false);
                    cw1Var.q3.m();
                    cw1Var.q3.setVisibility(4);
                    break;
                }
                break;
            case 1:
                cw1Var.Z9 = pl.M(30.0f);
                cw1Var.N7();
                break;
            case 2:
                if (cw1Var.fragmentView != null && (xr1Var = cw1Var.A0) != null) {
                    xr1Var.invalidate();
                    cw1Var.fragmentView.invalidate();
                    break;
                }
                break;
            case 3:
                cw1Var.R.setVisibility(4);
                break;
            case 4:
                if (animator.equals(cw1Var.v3)) {
                    cw1Var.v3 = null;
                    break;
                }
                break;
            case 5:
                if (animator.equals(cw1Var.v3)) {
                    cw1Var.v3 = null;
                    break;
                }
                break;
            case 6:
                if (animator.equals(cw1Var.w3)) {
                    cw1Var.x3 = 1.0f;
                    cw1Var.Tc();
                    cw1Var.w3 = null;
                    break;
                }
                break;
            case 7:
                if (animator.equals(cw1Var.w3)) {
                    cw1Var.x3 = 0.0f;
                    cw1Var.Tc();
                    cw1Var.w3 = null;
                    break;
                }
                break;
            case 8:
                cw1Var.h5 = null;
                break;
            case 9:
                cw1Var.db = 1.0f;
                cw1Var.a0.setVisibility(4);
                cw1Var.d1.setVisibility(4);
                cw1Var.N7();
                break;
            default:
                cw1Var.db = 0.0f;
                cw1Var.N7();
                break;
        }
    }
}
