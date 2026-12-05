// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class lk5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk5 b;

    public /* synthetic */ lk5(pk5 pk5Var, byte b) {
        this.a = b;
        this.b = pk5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pk5 pk5Var = this.b;
        switch (b) {
            case 0:
                pk5Var.d = null;
                xc5 xc5Var = new xc5(this, (byte) 11);
                pk5Var.e = xc5Var;
                pl.f3(xc5Var, pk5Var.w);
                break;
            default:
                pk5Var.setVisibility(4);
                pk5Var.c = null;
                pk5Var.d = null;
                break;
        }
    }
}
