// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                    qk3 qk3Var = bs9Var.a;
                    if (qk3Var != null) {
                        qk3Var.onPause();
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
