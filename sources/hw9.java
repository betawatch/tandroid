// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hw9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iw9 b;

    public /* synthetic */ hw9(iw9 iw9Var, byte b) {
        this.a = b;
        this.b = iw9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        iw9 iw9Var = this.b;
        switch (b) {
            case 0:
                if (iw9Var.h != null) {
                    iw9Var.h = null;
                    iw9Var.e = 0.0f;
                    iw9Var.g();
                    iw9Var.n.e();
                    bm3 bm3Var = iw9Var.a;
                    if (bm3Var != null) {
                        bm3Var.onPause();
                        iw9Var.a.onFragmentDestroy();
                        iw9Var.removeAllViews();
                        iw9Var.a = null;
                        ex7.e().k(ex7.A4, new Object[0]);
                    }
                    iw9Var.d(false);
                    break;
                }
                break;
            default:
                if (iw9Var.h != null) {
                    iw9Var.h = null;
                    iw9Var.d(true);
                    break;
                }
                break;
        }
    }
}
