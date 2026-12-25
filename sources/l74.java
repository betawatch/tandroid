// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class l74 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ n94 c;

    public /* synthetic */ l74(n94 n94Var, boolean z, byte b) {
        this.a = b;
        this.c = n94Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        n94 n94Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    n94Var.y.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    n94Var.H.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
