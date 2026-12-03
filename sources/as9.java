// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class as9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bs9 b;

    public /* synthetic */ as9(bs9 bs9Var, byte b) {
        this.a = b;
        this.b = bs9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bs9 bs9Var = this.b;
        switch (b) {
            case 0:
                if (bs9Var.h != null) {
                    bs9Var.h = null;
                    bs9Var.e = 0.0f;
                    bs9Var.g();
                    bs9Var.n.e();
                    rk3 rk3Var = bs9Var.a;
                    if (rk3Var != null) {
                        rk3Var.onPause();
                        bs9Var.a.onFragmentDestroy();
                        bs9Var.removeAllViews();
                        bs9Var.a = null;
                        es7.e().k(es7.u4, new Object[0]);
                    }
                    bs9Var.d(false);
                    break;
                }
                break;
            default:
                if (bs9Var.h != null) {
                    bs9Var.h = null;
                    bs9Var.d(true);
                    break;
                }
                break;
        }
    }
}
