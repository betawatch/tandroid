// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pp1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;

    public /* synthetic */ pp1(ku1 ku1Var, byte b) {
        this.a = b;
        this.b = ku1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        cr1 cr1Var;
        byte b = this.a;
        ku1 ku1Var = this.b;
        switch (b) {
            case 0:
                ku1Var.nb = 0.0f;
                ku1Var.W7();
                break;
            case 1:
                s sVar = ku1Var.u3;
                if (sVar != null) {
                    sVar.setIsMessageTransition(false);
                    ku1Var.u3.v();
                    ku1Var.u3.setVisibility(4);
                    break;
                }
                break;
            case 2:
                ku1Var.ja = pm.M(30.0f);
                ku1Var.W7();
                break;
            case 3:
                if (ku1Var.fragmentView != null && (cr1Var = ku1Var.E0) != null) {
                    cr1Var.invalidate();
                    ku1Var.fragmentView.invalidate();
                    break;
                }
                break;
            case 4:
                ku1Var.V.setVisibility(4);
                break;
            case 5:
                if (animator.equals(ku1Var.z3)) {
                    ku1Var.z3 = null;
                    break;
                }
                break;
            case 6:
                if (animator.equals(ku1Var.z3)) {
                    ku1Var.z3 = null;
                    break;
                }
                break;
            case 7:
                if (animator.equals(ku1Var.A3)) {
                    ku1Var.B3 = 1.0f;
                    ku1Var.od();
                    ku1Var.A3 = null;
                    break;
                }
                break;
            case 8:
                if (animator.equals(ku1Var.A3)) {
                    ku1Var.B3 = 0.0f;
                    ku1Var.od();
                    ku1Var.A3 = null;
                    break;
                }
                break;
            case 9:
                ku1Var.fa = false;
                if (animator.equals(ku1Var.z3)) {
                    ku1Var.z3 = null;
                    break;
                }
                break;
            case 10:
                ku1Var.m5 = null;
                break;
            default:
                ku1Var.nb = 1.0f;
                ku1Var.e0.setVisibility(4);
                ku1Var.h1.setVisibility(4);
                ku1Var.W7();
                break;
        }
    }
}
