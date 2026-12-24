// default package

import android.animation.AnimatorSet;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class rs0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vs0 b;
    public final /* synthetic */ AnimatorSet c;

    public /* synthetic */ rs0(vs0 vs0Var, AnimatorSet animatorSet, byte b) {
        this.a = b;
        this.b = vs0Var;
        this.c = animatorSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        AnimatorSet animatorSet = this.c;
        vs0 vs0Var = this.b;
        switch (b) {
            case 0:
                vs0Var.c.postOnAnimation(new rs0(vs0Var, animatorSet, (byte) 1));
                break;
            default:
                if (vs0Var.y == animatorSet) {
                    animatorSet.start();
                    break;
                }
                break;
        }
    }
}
