// default package

import android.animation.AnimatorSet;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
