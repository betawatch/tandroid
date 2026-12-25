// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class cs1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx1 b;

    public /* synthetic */ cs1(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        tt1 tt1Var;
        byte b = this.a;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                wx1Var.mb = 0.0f;
                wx1Var.T7();
                break;
            case 1:
                s sVar = wx1Var.u3;
                if (sVar != null) {
                    sVar.setIsMessageTransition(false);
                    wx1Var.u3.v();
                    wx1Var.u3.setVisibility(4);
                    break;
                }
                break;
            case 2:
                wx1Var.ia = cn.M(30.0f);
                wx1Var.T7();
                break;
            case 3:
                if (wx1Var.fragmentView != null && (tt1Var = wx1Var.E0) != null) {
                    tt1Var.invalidate();
                    wx1Var.fragmentView.invalidate();
                    break;
                }
                break;
            case 4:
                wx1Var.V.setVisibility(4);
                break;
            case 5:
                if (animator.equals(wx1Var.z3)) {
                    wx1Var.z3 = null;
                    break;
                }
                break;
            case 6:
                if (animator.equals(wx1Var.z3)) {
                    wx1Var.z3 = null;
                    break;
                }
                break;
            case 7:
                if (animator.equals(wx1Var.A3)) {
                    wx1Var.B3 = 1.0f;
                    wx1Var.id();
                    wx1Var.A3 = null;
                    break;
                }
                break;
            case 8:
                if (animator.equals(wx1Var.A3)) {
                    wx1Var.B3 = 0.0f;
                    wx1Var.id();
                    wx1Var.A3 = null;
                    break;
                }
                break;
            case 9:
                wx1Var.ea = false;
                if (animator.equals(wx1Var.z3)) {
                    wx1Var.z3 = null;
                    break;
                }
                break;
            case 10:
                wx1Var.l5 = null;
                break;
            default:
                wx1Var.mb = 1.0f;
                wx1Var.e0.setVisibility(4);
                wx1Var.h1.setVisibility(4);
                wx1Var.T7();
                break;
        }
    }
}
