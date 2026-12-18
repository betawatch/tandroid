// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mf6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nf6 b;
    public final /* synthetic */ of6 c;

    public /* synthetic */ mf6(of6 of6Var, nf6 nf6Var, byte b) {
        this.a = b;
        this.c = of6Var;
        this.b = nf6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        of6 of6Var = this.c;
        nf6 nf6Var = this.b;
        switch (b) {
            case 0:
                nf6Var.f = null;
                of6Var.a();
                break;
            default:
                nf6Var.f = null;
                of6Var.a();
                break;
        }
    }
}
