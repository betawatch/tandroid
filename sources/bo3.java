// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bo3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kg9 b;
    public final /* synthetic */ xi3 c;
    public final /* synthetic */ al3 d;

    public /* synthetic */ bo3(al3 al3Var, kg9 kg9Var, xi3 xi3Var, byte b) {
        this.a = b;
        this.d = al3Var;
        this.b = kg9Var;
        this.c = xi3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kg9 kg9Var = this.b;
        al3 al3Var = this.d;
        xi3 xi3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                xi3Var.setClipProgress(0.0f);
                xi3Var.setElevation(0.0f);
                al3Var.d(kg9Var);
                al3Var.x.remove(kg9Var);
                al3Var.A();
                break;
            default:
                animator.removeAllListeners();
                xi3Var.setClipProgress(0.0f);
                xi3Var.setElevation(0.0f);
                al3Var.d(kg9Var);
                al3Var.x.remove(kg9Var);
                al3Var.A();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        al3 al3Var = this.d;
        switch (b) {
            case 0:
                al3Var.y();
                break;
            default:
                al3Var.y();
                break;
        }
    }
}
