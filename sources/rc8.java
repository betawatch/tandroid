// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rc8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sc8 b;

    public /* synthetic */ rc8(sc8 sc8Var, byte b) {
        this.a = b;
        this.b = sc8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sc8 sc8Var = this.b;
        switch (b) {
            case 0:
                sc8Var.K = null;
                sc8Var.f.f(new p88(this, (byte) 3));
                break;
            default:
                sc8Var.f.f(new p88(this, (byte) 4));
                break;
        }
    }
}
