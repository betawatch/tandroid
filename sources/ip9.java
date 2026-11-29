// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ip9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jp9 b;

    public /* synthetic */ ip9(jp9 jp9Var, byte b) {
        this.a = b;
        this.b = jp9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jp9 jp9Var = this.b;
        switch (b) {
            case 0:
                if (jp9Var.h != null) {
                    jp9Var.h = null;
                    jp9Var.e = 0.0f;
                    jp9Var.g();
                    jp9Var.n.e();
                    zj3 zj3Var = jp9Var.a;
                    if (zj3Var != null) {
                        zj3Var.onPause();
                        jp9Var.a.onFragmentDestroy();
                        jp9Var.removeAllViews();
                        jp9Var.a = null;
                        op7.e().k(op7.u4, new Object[0]);
                    }
                    jp9Var.d(false);
                    break;
                }
                break;
            default:
                if (jp9Var.h != null) {
                    jp9Var.h = null;
                    jp9Var.d(true);
                    break;
                }
                break;
        }
    }
}
