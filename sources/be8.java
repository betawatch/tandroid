// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class be8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce8 b;

    public /* synthetic */ be8(ce8 ce8Var, byte b) {
        this.a = b;
        this.b = ce8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ce8 ce8Var = this.b;
        switch (b) {
            case 0:
                ce8Var.K = null;
                ce8Var.f.f(new s28(this, (byte) 9));
                break;
            default:
                ce8Var.f.f(new s28(this, (byte) 10));
                break;
        }
    }
}
