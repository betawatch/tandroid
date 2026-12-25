// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class tl3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am3 b;

    public /* synthetic */ tl3(am3 am3Var, byte b) {
        this.a = b;
        this.b = am3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        am3 am3Var = this.b;
        switch (b) {
            case 0:
                am3Var.Y3 = 1.0f;
                am3Var.b4 = null;
                am3Var.c4 = null;
                am3Var.d4 = null;
                am3Var.invalidate();
                break;
            case 1:
                am3Var.Z3 = 1.0f;
                am3Var.invalidate();
                break;
            default:
                int i = (am3Var.V2 ? 1 : 0) + (am3Var.T2 ? 2 : 0) + (am3Var.U2 ? 4 : 0);
                int i2 = am3Var.y4;
                if (i2 != i) {
                    am3Var.D(i2, i);
                } else {
                    am3Var.C4 = false;
                    am3Var.A4 = i2;
                }
                am3Var.invalidate();
                break;
        }
    }
}
