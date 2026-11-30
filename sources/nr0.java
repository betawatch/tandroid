// default package

import android.animation.AnimatorSet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class nr0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rr0 b;
    public final /* synthetic */ AnimatorSet c;

    public /* synthetic */ nr0(rr0 rr0Var, AnimatorSet animatorSet, byte b) {
        this.a = b;
        this.b = rr0Var;
        this.c = animatorSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        AnimatorSet animatorSet = this.c;
        rr0 rr0Var = this.b;
        switch (b) {
            case 0:
                rr0Var.c.postOnAnimation(new nr0(rr0Var, animatorSet, (byte) 1));
                break;
            default:
                if (rr0Var.y == animatorSet) {
                    animatorSet.start();
                    break;
                }
                break;
        }
    }
}
