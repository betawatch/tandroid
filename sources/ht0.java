// default package

import android.animation.AnimatorSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ht0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kt0 b;
    public final /* synthetic */ AnimatorSet c;

    public /* synthetic */ ht0(kt0 kt0Var, AnimatorSet animatorSet, byte b) {
        this.a = b;
        this.b = kt0Var;
        this.c = animatorSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        AnimatorSet animatorSet = this.c;
        kt0 kt0Var = this.b;
        switch (b) {
            case 0:
                kt0Var.c.postOnAnimation(new ht0(kt0Var, animatorSet, (byte) 1));
                break;
            default:
                if (kt0Var.y == animatorSet) {
                    animatorSet.start();
                    break;
                }
                break;
        }
    }
}
