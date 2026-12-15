// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class d68 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e68 b;

    public /* synthetic */ d68(e68 e68Var, byte b) {
        this.a = b;
        this.b = e68Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e68 e68Var = this.b;
        switch (b) {
            case 0:
                e68Var.K = null;
                e68Var.f.f(new j28(this, (byte) 2));
                break;
            default:
                e68Var.f.f(new j28(this, (byte) 3));
                break;
        }
    }
}
