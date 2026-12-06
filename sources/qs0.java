// default package

import android.animation.AnimatorSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class qs0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ us0 b;
    public final /* synthetic */ AnimatorSet c;

    public /* synthetic */ qs0(us0 us0Var, AnimatorSet animatorSet, byte b) {
        this.a = b;
        this.b = us0Var;
        this.c = animatorSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        AnimatorSet animatorSet = this.c;
        us0 us0Var = this.b;
        switch (b) {
            case 0:
                us0Var.c.postOnAnimation(new qs0(us0Var, animatorSet, (byte) 1));
                break;
            default:
                if (us0Var.y == animatorSet) {
                    animatorSet.start();
                    break;
                }
                break;
        }
    }
}
