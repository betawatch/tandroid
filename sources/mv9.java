// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mv9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nv9 b;

    public /* synthetic */ mv9(nv9 nv9Var, byte b) {
        this.a = b;
        this.b = nv9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nv9 nv9Var = this.b;
        switch (b) {
            case 0:
                if (nv9Var.h != null) {
                    nv9Var.h = null;
                    nv9Var.e = 0.0f;
                    nv9Var.g();
                    nv9Var.n.e();
                    nl3 nl3Var = nv9Var.a;
                    if (nl3Var != null) {
                        nl3Var.onPause();
                        nv9Var.a.onFragmentDestroy();
                        nv9Var.removeAllViews();
                        nv9Var.a = null;
                        rv7.e().k(rv7.w4, new Object[0]);
                    }
                    nv9Var.d(false);
                    break;
                }
                break;
            default:
                if (nv9Var.h != null) {
                    nv9Var.h = null;
                    nv9Var.d(true);
                    break;
                }
                break;
        }
    }
}
