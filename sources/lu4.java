// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class lu4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qu4 b;

    public /* synthetic */ lu4(qu4 qu4Var, byte b) {
        this.a = b;
        this.b = qu4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qu4 qu4Var = this.b;
        switch (b) {
            case 0:
                qu4Var.a.c(false, true);
                break;
            default:
                qu4Var.z = null;
                break;
        }
    }
}
