// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class e6a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g6a b;

    public /* synthetic */ e6a(g6a g6aVar, byte b) {
        this.a = b;
        this.b = g6aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g6a g6aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                g6aVar.J = null;
                break;
            case 1:
                super.onAnimationEnd(animator);
                g6aVar.J = null;
                break;
            default:
                super.onAnimationEnd(animator);
                g6aVar.O = 0.0f;
                g6aVar.J = null;
                g6aVar.N = false;
                g6aVar.d(true, false);
                break;
        }
    }
}
