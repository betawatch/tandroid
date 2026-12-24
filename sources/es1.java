// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class es1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx1 b;

    public /* synthetic */ es1(yx1 yx1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        vt1 vt1Var;
        byte b = this.a;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                yx1Var.mb = 0.0f;
                yx1Var.T7();
                break;
            case 1:
                s sVar = yx1Var.u3;
                if (sVar != null) {
                    sVar.setIsMessageTransition(false);
                    yx1Var.u3.v();
                    yx1Var.u3.setVisibility(4);
                    break;
                }
                break;
            case 2:
                yx1Var.ia = cn.M(30.0f);
                yx1Var.T7();
                break;
            case 3:
                if (yx1Var.fragmentView != null && (vt1Var = yx1Var.E0) != null) {
                    vt1Var.invalidate();
                    yx1Var.fragmentView.invalidate();
                    break;
                }
                break;
            case 4:
                yx1Var.V.setVisibility(4);
                break;
            case 5:
                if (animator.equals(yx1Var.z3)) {
                    yx1Var.z3 = null;
                    break;
                }
                break;
            case 6:
                if (animator.equals(yx1Var.z3)) {
                    yx1Var.z3 = null;
                    break;
                }
                break;
            case 7:
                if (animator.equals(yx1Var.A3)) {
                    yx1Var.B3 = 1.0f;
                    yx1Var.hd();
                    yx1Var.A3 = null;
                    break;
                }
                break;
            case 8:
                if (animator.equals(yx1Var.A3)) {
                    yx1Var.B3 = 0.0f;
                    yx1Var.hd();
                    yx1Var.A3 = null;
                    break;
                }
                break;
            case 9:
                yx1Var.ea = false;
                if (animator.equals(yx1Var.z3)) {
                    yx1Var.z3 = null;
                    break;
                }
                break;
            case 10:
                yx1Var.l5 = null;
                break;
            default:
                yx1Var.mb = 1.0f;
                yx1Var.e0.setVisibility(4);
                yx1Var.h1.setVisibility(4);
                yx1Var.T7();
                break;
        }
    }
}
