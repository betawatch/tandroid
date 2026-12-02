// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class nq1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;

    public /* synthetic */ nq1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        jr1 jr1Var;
        byte b = this.a;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                r rVar = ov1Var.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(false);
                    ov1Var.q3.m();
                    ov1Var.q3.setVisibility(4);
                    break;
                }
                break;
            case 1:
                ov1Var.Z9 = gl.M(30.0f);
                ov1Var.N7();
                break;
            case 2:
                if (ov1Var.fragmentView != null && (jr1Var = ov1Var.A0) != null) {
                    jr1Var.invalidate();
                    ov1Var.fragmentView.invalidate();
                    break;
                }
                break;
            case 3:
                ov1Var.R.setVisibility(4);
                break;
            case 4:
                if (animator.equals(ov1Var.v3)) {
                    ov1Var.v3 = null;
                    break;
                }
                break;
            case 5:
                if (animator.equals(ov1Var.v3)) {
                    ov1Var.v3 = null;
                    break;
                }
                break;
            case 6:
                if (animator.equals(ov1Var.w3)) {
                    ov1Var.x3 = 1.0f;
                    ov1Var.Sc();
                    ov1Var.w3 = null;
                    break;
                }
                break;
            case 7:
                if (animator.equals(ov1Var.w3)) {
                    ov1Var.x3 = 0.0f;
                    ov1Var.Sc();
                    ov1Var.w3 = null;
                    break;
                }
                break;
            case 8:
                ov1Var.h5 = null;
                break;
            case 9:
                ov1Var.db = 1.0f;
                ov1Var.a0.setVisibility(4);
                ov1Var.d1.setVisibility(4);
                ov1Var.N7();
                break;
            default:
                ov1Var.db = 0.0f;
                ov1Var.N7();
                break;
        }
    }
}
