// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class kr9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lr9 b;

    public /* synthetic */ kr9(lr9 lr9Var, byte b) {
        this.a = b;
        this.b = lr9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lr9 lr9Var = this.b;
        switch (b) {
            case 0:
                if (lr9Var.h != null) {
                    lr9Var.h = null;
                    lr9Var.e = 0.0f;
                    lr9Var.g();
                    lr9Var.n.e();
                    xj3 xj3Var = lr9Var.a;
                    if (xj3Var != null) {
                        xj3Var.onPause();
                        lr9Var.a.onFragmentDestroy();
                        lr9Var.removeAllViews();
                        lr9Var.a = null;
                        or7.e().k(or7.u4, new Object[0]);
                    }
                    lr9Var.d(false);
                    break;
                }
                break;
            default:
                if (lr9Var.h != null) {
                    lr9Var.h = null;
                    lr9Var.d(true);
                    break;
                }
                break;
        }
    }
}
