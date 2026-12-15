// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pv9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qv9 b;

    public /* synthetic */ pv9(qv9 qv9Var, byte b) {
        this.a = b;
        this.b = qv9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qv9 qv9Var = this.b;
        switch (b) {
            case 0:
                if (qv9Var.h != null) {
                    qv9Var.h = null;
                    qv9Var.e = 0.0f;
                    qv9Var.g();
                    qv9Var.n.e();
                    nl3 nl3Var = qv9Var.a;
                    if (nl3Var != null) {
                        nl3Var.onPause();
                        qv9Var.a.onFragmentDestroy();
                        qv9Var.removeAllViews();
                        qv9Var.a = null;
                        uv7.e().k(uv7.w4, new Object[0]);
                    }
                    qv9Var.d(false);
                    break;
                }
                break;
            default:
                if (qv9Var.h != null) {
                    qv9Var.h = null;
                    qv9Var.d(true);
                    break;
                }
                break;
        }
    }
}
