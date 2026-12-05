// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ft9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gt9 b;

    public /* synthetic */ ft9(gt9 gt9Var, byte b) {
        this.a = b;
        this.b = gt9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gt9 gt9Var = this.b;
        switch (b) {
            case 0:
                if (gt9Var.h != null) {
                    gt9Var.h = null;
                    gt9Var.e = 0.0f;
                    gt9Var.g();
                    gt9Var.n.e();
                    qk3 qk3Var = gt9Var.a;
                    if (qk3Var != null) {
                        qk3Var.onPause();
                        gt9Var.a.onFragmentDestroy();
                        gt9Var.removeAllViews();
                        gt9Var.a = null;
                        rt7.e().k(rt7.w4, new Object[0]);
                    }
                    gt9Var.d(false);
                    break;
                }
                break;
            default:
                if (gt9Var.h != null) {
                    gt9Var.h = null;
                    gt9Var.d(true);
                    break;
                }
                break;
        }
    }
}
