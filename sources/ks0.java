// default package

import android.animation.AnimatorSet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class ks0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ os0 b;
    public final /* synthetic */ AnimatorSet c;

    public /* synthetic */ ks0(os0 os0Var, AnimatorSet animatorSet, byte b) {
        this.a = b;
        this.b = os0Var;
        this.c = animatorSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        AnimatorSet animatorSet = this.c;
        os0 os0Var = this.b;
        switch (b) {
            case 0:
                os0Var.c.postOnAnimation(new ks0(os0Var, animatorSet, (byte) 1));
                break;
            default:
                if (os0Var.y == animatorSet) {
                    animatorSet.start();
                    break;
                }
                break;
        }
    }
}
