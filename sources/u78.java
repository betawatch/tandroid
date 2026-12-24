// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class u78 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v78 b;

    public /* synthetic */ u78(v78 v78Var, byte b) {
        this.a = b;
        this.b = v78Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v78 v78Var = this.b;
        switch (b) {
            case 0:
                v78Var.K = null;
                v78Var.f.f(new a58(this, (byte) 1));
                break;
            default:
                v78Var.f.f(new a58(this, (byte) 2));
                break;
        }
    }
}
