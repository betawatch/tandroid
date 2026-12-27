// default package

import android.animation.AnimatorSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class eu0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iu0 b;
    public final /* synthetic */ AnimatorSet c;

    public /* synthetic */ eu0(iu0 iu0Var, AnimatorSet animatorSet, byte b) {
        this.a = b;
        this.b = iu0Var;
        this.c = animatorSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        AnimatorSet animatorSet = this.c;
        iu0 iu0Var = this.b;
        switch (b) {
            case 0:
                iu0Var.c.postOnAnimation(new eu0(iu0Var, animatorSet, (byte) 1));
                break;
            default:
                if (iu0Var.y == animatorSet) {
                    animatorSet.start();
                    break;
                }
                break;
        }
    }
}
