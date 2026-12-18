// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qn4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wn4 b;

    public /* synthetic */ qn4(wn4 wn4Var, byte b) {
        this.a = b;
        this.b = wn4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wn4 wn4Var = this.b;
        switch (b) {
            case 0:
                if (wn4Var.G0 == animator) {
                    wn4Var.G0 = null;
                    break;
                }
                break;
            default:
                wn4Var.c0 = wn4Var.h0;
                wn4Var.g0 = wn4Var.k0;
                wn4Var.d0 = wn4Var.i0;
                wn4Var.e0 = wn4Var.j0;
                wn4Var.h0 = -1;
                wn4Var.i0 = -1;
                wn4Var.j0 = -1;
                wn4Var.k0 = -1;
                break;
        }
    }
}
