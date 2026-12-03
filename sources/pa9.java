// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class pa9 extends AnimatorListenerAdapter {
    public final /* synthetic */ oa9 a;
    public final /* synthetic */ qa9 b;

    public pa9(qa9 qa9Var, oa9 oa9Var) {
        this.b = qa9Var;
        this.a = oa9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        oa9 oa9Var = this.a;
        oa9Var.setLayerType(0, null);
        this.b.d.removeView(oa9Var);
    }
}
