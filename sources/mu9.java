// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class mu9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nu9 b;

    public /* synthetic */ mu9(nu9 nu9Var, byte b) {
        this.a = b;
        this.b = nu9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nu9 nu9Var = this.b;
        switch (b) {
            case 0:
                if (nu9Var.h != null) {
                    nu9Var.h = null;
                    nu9Var.e = 0.0f;
                    nu9Var.g();
                    nu9Var.n.e();
                    al3 al3Var = nu9Var.a;
                    if (al3Var != null) {
                        al3Var.onPause();
                        nu9Var.a.onFragmentDestroy();
                        nu9Var.removeAllViews();
                        nu9Var.a = null;
                        dv7.e().k(dv7.w4, new Object[0]);
                    }
                    nu9Var.d(false);
                    break;
                }
                break;
            default:
                if (nu9Var.h != null) {
                    nu9Var.h = null;
                    nu9Var.d(true);
                    break;
                }
                break;
        }
    }
}
