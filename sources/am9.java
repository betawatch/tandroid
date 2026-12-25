// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class am9 extends AnimatorListenerAdapter {
    public final /* synthetic */ zl9 a;
    public final /* synthetic */ bm9 b;

    public am9(bm9 bm9Var, zl9 zl9Var) {
        this.b = bm9Var;
        this.a = zl9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        zl9 zl9Var = this.a;
        zl9Var.setLayerType(0, null);
        this.b.d.removeView(zl9Var);
    }
}
