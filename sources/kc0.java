// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class kc0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wc0 b;

    public /* synthetic */ kc0(wc0 wc0Var, byte b) {
        this.a = b;
        this.b = wc0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wc0 wc0Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                wc0Var.f = false;
                break;
            default:
                wc0Var.q0(false, wc0Var.G ? 1.0f : 0.0f);
                wc0Var.G = false;
                break;
        }
    }
}
