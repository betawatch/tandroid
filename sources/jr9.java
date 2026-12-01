// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jr9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kr9 b;

    public /* synthetic */ jr9(kr9 kr9Var, byte b) {
        this.a = b;
        this.b = kr9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kr9 kr9Var = this.b;
        switch (b) {
            case 0:
                if (kr9Var.h != null) {
                    kr9Var.h = null;
                    kr9Var.e = 0.0f;
                    kr9Var.g();
                    kr9Var.n.e();
                    xj3 xj3Var = kr9Var.a;
                    if (xj3Var != null) {
                        xj3Var.onPause();
                        kr9Var.a.onFragmentDestroy();
                        kr9Var.removeAllViews();
                        kr9Var.a = null;
                        nr7.e().k(nr7.u4, new Object[0]);
                    }
                    kr9Var.d(false);
                    break;
                }
                break;
            default:
                if (kr9Var.h != null) {
                    kr9Var.h = null;
                    kr9Var.d(true);
                    break;
                }
                break;
        }
    }
}
