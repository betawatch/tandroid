// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ga6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ha6 b;
    public final /* synthetic */ ia6 c;

    public /* synthetic */ ga6(ia6 ia6Var, ha6 ha6Var, byte b) {
        this.a = b;
        this.c = ia6Var;
        this.b = ha6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ia6 ia6Var = this.c;
        ha6 ha6Var = this.b;
        switch (b) {
            case 0:
                ha6Var.f = null;
                ia6Var.a();
                break;
            default:
                ha6Var.f = null;
                ia6Var.a();
                break;
        }
    }
}
