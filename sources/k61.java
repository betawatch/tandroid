// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class k61 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l61 b;

    public /* synthetic */ k61(l61 l61Var, byte b) {
        this.a = b;
        this.b = l61Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l61 l61Var = this.b;
        switch (b) {
            case 0:
                l61Var.N = false;
                l61Var.e.t(null, false, true);
                break;
            default:
                l61Var.U = 1.0f;
                l61Var.invalidate();
                break;
        }
    }
}
