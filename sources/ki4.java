// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ki4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qi4 b;

    public /* synthetic */ ki4(qi4 qi4Var, byte b) {
        this.a = b;
        this.b = qi4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qi4 qi4Var = this.b;
        switch (b) {
            case 0:
                if (qi4Var.G0 == animator) {
                    qi4Var.G0 = null;
                    break;
                }
                break;
            default:
                qi4Var.c0 = qi4Var.h0;
                qi4Var.g0 = qi4Var.k0;
                qi4Var.d0 = qi4Var.i0;
                qi4Var.e0 = qi4Var.j0;
                qi4Var.h0 = -1;
                qi4Var.i0 = -1;
                qi4Var.j0 = -1;
                qi4Var.k0 = -1;
                break;
        }
    }
}
