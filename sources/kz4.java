// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class kz4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lz4 b;

    public /* synthetic */ kz4(lz4 lz4Var, byte b) {
        this.a = b;
        this.b = lz4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lz4 lz4Var = this.b;
        switch (b) {
            case 0:
                e38.f(lz4Var.r.a).j(lz4Var.f);
                lz4Var.requestLayout();
                break;
            default:
                lz4Var.d = null;
                lz4Var.a = null;
                lz4Var.b = false;
                break;
        }
    }
}
