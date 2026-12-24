// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class lc0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xc0 b;

    public /* synthetic */ lc0(xc0 xc0Var, byte b) {
        this.a = b;
        this.b = xc0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xc0 xc0Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                xc0Var.f = false;
                break;
            default:
                xc0Var.q0(false, xc0Var.G ? 1.0f : 0.0f);
                xc0Var.G = false;
                break;
        }
    }
}
