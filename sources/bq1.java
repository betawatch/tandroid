// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bq1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;

    public /* synthetic */ bq1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        yq1 yq1Var;
        byte b = this.a;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                r rVar = cv1Var.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(false);
                    cv1Var.q3.m();
                    cv1Var.q3.setVisibility(4);
                    break;
                }
                break;
            case 1:
                cv1Var.Z9 = hl.M(30.0f);
                cv1Var.M7();
                break;
            case 2:
                if (cv1Var.fragmentView != null && (yq1Var = cv1Var.A0) != null) {
                    yq1Var.invalidate();
                    cv1Var.fragmentView.invalidate();
                    break;
                }
                break;
            case 3:
                cv1Var.R.setVisibility(4);
                break;
            case 4:
                if (animator.equals(cv1Var.v3)) {
                    cv1Var.v3 = null;
                    break;
                }
                break;
            case 5:
                if (animator.equals(cv1Var.v3)) {
                    cv1Var.v3 = null;
                    break;
                }
                break;
            case 6:
                if (animator.equals(cv1Var.w3)) {
                    cv1Var.x3 = 1.0f;
                    cv1Var.Sc();
                    cv1Var.w3 = null;
                    break;
                }
                break;
            case 7:
                if (animator.equals(cv1Var.w3)) {
                    cv1Var.x3 = 0.0f;
                    cv1Var.Sc();
                    cv1Var.w3 = null;
                    break;
                }
                break;
            case 8:
                cv1Var.h5 = null;
                break;
            case 9:
                cv1Var.db = 1.0f;
                cv1Var.a0.setVisibility(4);
                cv1Var.d1.setVisibility(4);
                cv1Var.M7();
                break;
            default:
                cv1Var.db = 0.0f;
                cv1Var.M7();
                break;
        }
    }
}
