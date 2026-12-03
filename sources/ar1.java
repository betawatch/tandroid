// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ar1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;

    public /* synthetic */ ar1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        wr1 wr1Var;
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                r rVar = bw1Var.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(false);
                    bw1Var.q3.m();
                    bw1Var.q3.setVisibility(4);
                    break;
                }
                break;
            case 1:
                bw1Var.Z9 = ol.M(30.0f);
                bw1Var.N7();
                break;
            case 2:
                if (bw1Var.fragmentView != null && (wr1Var = bw1Var.A0) != null) {
                    wr1Var.invalidate();
                    bw1Var.fragmentView.invalidate();
                    break;
                }
                break;
            case 3:
                bw1Var.R.setVisibility(4);
                break;
            case 4:
                if (animator.equals(bw1Var.v3)) {
                    bw1Var.v3 = null;
                    break;
                }
                break;
            case 5:
                if (animator.equals(bw1Var.v3)) {
                    bw1Var.v3 = null;
                    break;
                }
                break;
            case 6:
                if (animator.equals(bw1Var.w3)) {
                    bw1Var.x3 = 1.0f;
                    bw1Var.Tc();
                    bw1Var.w3 = null;
                    break;
                }
                break;
            case 7:
                if (animator.equals(bw1Var.w3)) {
                    bw1Var.x3 = 0.0f;
                    bw1Var.Tc();
                    bw1Var.w3 = null;
                    break;
                }
                break;
            case 8:
                bw1Var.h5 = null;
                break;
            case 9:
                bw1Var.db = 1.0f;
                bw1Var.a0.setVisibility(4);
                bw1Var.d1.setVisibility(4);
                bw1Var.N7();
                break;
            default:
                bw1Var.db = 0.0f;
                bw1Var.N7();
                break;
        }
    }
}
