// default package

import android.animation.AnimatorSet;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class ls0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ps0 b;
    public final /* synthetic */ AnimatorSet c;

    public /* synthetic */ ls0(ps0 ps0Var, AnimatorSet animatorSet, byte b) {
        this.a = b;
        this.b = ps0Var;
        this.c = animatorSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        AnimatorSet animatorSet = this.c;
        ps0 ps0Var = this.b;
        switch (b) {
            case 0:
                ps0Var.c.postOnAnimation(new ls0(ps0Var, animatorSet, (byte) 1));
                break;
            default:
                if (ps0Var.y == animatorSet) {
                    animatorSet.start();
                    break;
                }
                break;
        }
    }
}
