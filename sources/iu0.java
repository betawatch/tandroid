// default package

import android.animation.AnimatorSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class iu0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mu0 b;
    public final /* synthetic */ AnimatorSet c;

    public /* synthetic */ iu0(mu0 mu0Var, AnimatorSet animatorSet, byte b) {
        this.a = b;
        this.b = mu0Var;
        this.c = animatorSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        AnimatorSet animatorSet = this.c;
        mu0 mu0Var = this.b;
        switch (b) {
            case 0:
                mu0Var.c.postOnAnimation(new iu0(mu0Var, animatorSet, (byte) 1));
                break;
            default:
                if (mu0Var.y == animatorSet) {
                    animatorSet.start();
                    break;
                }
                break;
        }
    }
}
