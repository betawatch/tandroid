// default package

import android.animation.AnimatorSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class ju0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nu0 b;
    public final /* synthetic */ AnimatorSet c;

    public /* synthetic */ ju0(nu0 nu0Var, AnimatorSet animatorSet, byte b) {
        this.a = b;
        this.b = nu0Var;
        this.c = animatorSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        AnimatorSet animatorSet = this.c;
        nu0 nu0Var = this.b;
        switch (b) {
            case 0:
                nu0Var.c.postOnAnimation(new ju0(nu0Var, animatorSet, (byte) 1));
                break;
            default:
                if (nu0Var.y == animatorSet) {
                    animatorSet.start();
                    break;
                }
                break;
        }
    }
}
