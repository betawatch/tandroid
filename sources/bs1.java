// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bs1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw1 b;

    public /* synthetic */ bs1(zw1 zw1Var, byte b) {
        this.a = b;
        this.b = zw1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        xs1 xs1Var;
        byte b = this.a;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                s sVar = zw1Var.t3;
                if (sVar != null) {
                    sVar.setIsMessageTransition(false);
                    zw1Var.t3.v();
                    zw1Var.t3.setVisibility(4);
                    break;
                }
                break;
            case 1:
                zw1Var.ga = cm.M(30.0f);
                zw1Var.R7();
                break;
            case 2:
                if (zw1Var.fragmentView != null && (xs1Var = zw1Var.D0) != null) {
                    xs1Var.invalidate();
                    zw1Var.fragmentView.invalidate();
                    break;
                }
                break;
            case 3:
                zw1Var.U.setVisibility(4);
                break;
            case 4:
                if (animator.equals(zw1Var.y3)) {
                    zw1Var.y3 = null;
                    break;
                }
                break;
            case 5:
                if (animator.equals(zw1Var.y3)) {
                    zw1Var.y3 = null;
                    break;
                }
                break;
            case 6:
                if (animator.equals(zw1Var.z3)) {
                    zw1Var.A3 = 1.0f;
                    zw1Var.bd();
                    zw1Var.z3 = null;
                    break;
                }
                break;
            case 7:
                if (animator.equals(zw1Var.z3)) {
                    zw1Var.A3 = 0.0f;
                    zw1Var.bd();
                    zw1Var.z3 = null;
                    break;
                }
                break;
            case 8:
                zw1Var.ca = false;
                if (animator.equals(zw1Var.y3)) {
                    zw1Var.y3 = null;
                    break;
                }
                break;
            case 9:
                zw1Var.k5 = null;
                break;
            case 10:
                zw1Var.kb = 1.0f;
                zw1Var.d0.setVisibility(4);
                zw1Var.g1.setVisibility(4);
                zw1Var.R7();
                break;
            default:
                zw1Var.kb = 0.0f;
                zw1Var.R7();
                break;
        }
    }
}
