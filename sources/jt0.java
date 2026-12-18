// default package

import android.animation.AnimatorSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class jt0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt0 b;
    public final /* synthetic */ AnimatorSet c;

    public /* synthetic */ jt0(nt0 nt0Var, AnimatorSet animatorSet, byte b) {
        this.a = b;
        this.b = nt0Var;
        this.c = animatorSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        AnimatorSet animatorSet = this.c;
        nt0 nt0Var = this.b;
        switch (b) {
            case 0:
                nt0Var.c.postOnAnimation(new jt0(nt0Var, animatorSet, (byte) 1));
                break;
            default:
                if (nt0Var.y == animatorSet) {
                    animatorSet.start();
                    break;
                }
                break;
        }
    }
}
