// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class sm5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ um5 b;

    public /* synthetic */ sm5(um5 um5Var, byte b) {
        this.a = b;
        this.b = um5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        um5 um5Var = this.b;
        switch (b) {
            case 0:
                um5Var.I = false;
                um5Var.invalidate();
                break;
            case 1:
                tm5 tm5Var = um5Var.e0;
                float f = um5Var.c0 ? 0.0f : 1.0f;
                um5Var.d0 = f;
                tm5Var.setAlpha(f);
                tm5Var.setVisibility(um5Var.c0 ? 8 : 0);
                um5Var.a.invalidate();
                break;
            case 2:
                super.onAnimationEnd(animator);
                um5Var.K0 = null;
                qm5 qm5Var = um5Var.a;
                qm5Var.setRotationY(0.0f);
                if (!um5Var.L0) {
                    qm5Var.d.a();
                    break;
                }
                break;
            case 3:
                um5Var.I = false;
                break;
            default:
                um5Var.I = false;
                break;
        }
    }
}
