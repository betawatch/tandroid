// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class fx5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gx5 b;

    public /* synthetic */ fx5(gx5 gx5Var, byte b) {
        this.a = b;
        this.b = gx5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gx5 gx5Var = this.b;
        switch (b) {
            case 0:
                gx5Var.e.T1 = null;
                gx5Var.requestLayout();
                break;
            default:
                gx5Var.e.T1 = null;
                gx5Var.a = false;
                break;
        }
    }
}
