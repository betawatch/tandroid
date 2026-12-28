// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class nu9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ou9 b;

    public /* synthetic */ nu9(ou9 ou9Var, byte b) {
        this.a = b;
        this.b = ou9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ou9 ou9Var = this.b;
        switch (b) {
            case 0:
                if (ou9Var.h != null) {
                    ou9Var.h = null;
                    ou9Var.e = 0.0f;
                    ou9Var.g();
                    ou9Var.n.e();
                    am3 am3Var = ou9Var.a;
                    if (am3Var != null) {
                        am3Var.onPause();
                        ou9Var.a.onFragmentDestroy();
                        ou9Var.removeAllViews();
                        ou9Var.a = null;
                        yv7.e().k(yv7.A4, new Object[0]);
                    }
                    ou9Var.d(false);
                    break;
                }
                break;
            default:
                if (ou9Var.h != null) {
                    ou9Var.h = null;
                    ou9Var.d(true);
                    break;
                }
                break;
        }
    }
}
