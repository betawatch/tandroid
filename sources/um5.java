// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class um5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ym5 b;

    public /* synthetic */ um5(ym5 ym5Var, byte b) {
        this.a = b;
        this.b = ym5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ym5 ym5Var = this.b;
        switch (b) {
            case 0:
                ym5Var.d = null;
                ra5 ra5Var = new ra5(this, (byte) 14);
                ym5Var.e = ra5Var;
                bm.g3(ra5Var, ym5Var.w);
                break;
            default:
                ym5Var.setVisibility(4);
                ym5Var.c = null;
                ym5Var.d = null;
                break;
        }
    }
}
