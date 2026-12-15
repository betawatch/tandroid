// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class hg8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kg8 b;

    public /* synthetic */ hg8(kg8 kg8Var, byte b) {
        this.a = b;
        this.b = kg8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kg8 kg8Var = this.b;
        switch (b) {
            case 0:
                kg8Var.s1 = null;
                break;
            default:
                kg8Var.t1 = null;
                break;
        }
    }
}
