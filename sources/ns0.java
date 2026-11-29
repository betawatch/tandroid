// default package

import android.animation.AnimatorSet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class ns0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rs0 b;
    public final /* synthetic */ AnimatorSet c;

    public /* synthetic */ ns0(rs0 rs0Var, AnimatorSet animatorSet, byte b) {
        this.a = b;
        this.b = rs0Var;
        this.c = animatorSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        AnimatorSet animatorSet = this.c;
        rs0 rs0Var = this.b;
        switch (b) {
            case 0:
                rs0Var.c.postOnAnimation(new ns0(rs0Var, animatorSet, (byte) 1));
                break;
            default:
                if (rs0Var.y == animatorSet) {
                    animatorSet.start();
                    break;
                }
                break;
        }
    }
}
