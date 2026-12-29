// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pq1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;

    public /* synthetic */ pq1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        es1 es1Var;
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.nb = 0.0f;
                yv1Var.W7();
                break;
            case 1:
                s sVar = yv1Var.u3;
                if (sVar != null) {
                    sVar.setIsMessageTransition(false);
                    yv1Var.u3.v();
                    yv1Var.u3.setVisibility(4);
                    break;
                }
                break;
            case 2:
                yv1Var.ja = nm.M(30.0f);
                yv1Var.W7();
                break;
            case 3:
                if (yv1Var.fragmentView != null && (es1Var = yv1Var.E0) != null) {
                    es1Var.invalidate();
                    yv1Var.fragmentView.invalidate();
                    break;
                }
                break;
            case 4:
                yv1Var.V.setVisibility(4);
                break;
            case 5:
                if (animator.equals(yv1Var.z3)) {
                    yv1Var.z3 = null;
                    break;
                }
                break;
            case 6:
                if (animator.equals(yv1Var.z3)) {
                    yv1Var.z3 = null;
                    break;
                }
                break;
            case 7:
                if (animator.equals(yv1Var.A3)) {
                    yv1Var.B3 = 1.0f;
                    yv1Var.od();
                    yv1Var.A3 = null;
                    break;
                }
                break;
            case 8:
                if (animator.equals(yv1Var.A3)) {
                    yv1Var.B3 = 0.0f;
                    yv1Var.od();
                    yv1Var.A3 = null;
                    break;
                }
                break;
            case 9:
                yv1Var.fa = false;
                if (animator.equals(yv1Var.z3)) {
                    yv1Var.z3 = null;
                    break;
                }
                break;
            case 10:
                yv1Var.m5 = null;
                break;
            default:
                yv1Var.nb = 1.0f;
                yv1Var.e0.setVisibility(4);
                yv1Var.h1.setVisibility(4);
                yv1Var.W7();
                break;
        }
    }
}
