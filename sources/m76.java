// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class m76 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n76 b;
    public final /* synthetic */ o76 c;

    public /* synthetic */ m76(o76 o76Var, n76 n76Var, byte b) {
        this.a = b;
        this.c = o76Var;
        this.b = n76Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o76 o76Var = this.c;
        n76 n76Var = this.b;
        switch (b) {
            case 0:
                n76Var.f = null;
                o76Var.a();
                break;
            default:
                n76Var.f = null;
                o76Var.a();
                break;
        }
    }
}
