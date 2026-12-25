// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mk5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ um5 b;
    public final /* synthetic */ ul5 c;

    public /* synthetic */ mk5(ul5 ul5Var, um5 um5Var, byte b) {
        this.a = b;
        this.c = ul5Var;
        this.b = um5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ul5 ul5Var = this.c;
        um5 um5Var = this.b;
        switch (b) {
            case 0:
                if (um5Var.getParent() != null) {
                    ul5Var.b.removeView(um5Var);
                    break;
                }
                break;
            default:
                if (um5Var.getParent() != null) {
                    ul5Var.b.removeView(um5Var);
                    break;
                }
                break;
        }
    }
}
