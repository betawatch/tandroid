// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class am3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zc9 b;
    public final /* synthetic */ tg3 c;
    public final /* synthetic */ xi3 d;

    public /* synthetic */ am3(xi3 xi3Var, zc9 zc9Var, tg3 tg3Var, byte b) {
        this.a = b;
        this.d = xi3Var;
        this.b = zc9Var;
        this.c = tg3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zc9 zc9Var = this.b;
        xi3 xi3Var = this.d;
        tg3 tg3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                tg3Var.setClipProgress(0.0f);
                tg3Var.setElevation(0.0f);
                xi3Var.d(zc9Var);
                xi3Var.x.remove(zc9Var);
                xi3Var.A();
                break;
            default:
                animator.removeAllListeners();
                tg3Var.setClipProgress(0.0f);
                tg3Var.setElevation(0.0f);
                xi3Var.d(zc9Var);
                xi3Var.x.remove(zc9Var);
                xi3Var.A();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        xi3 xi3Var = this.d;
        switch (b) {
            case 0:
                xi3Var.y();
                break;
            default:
                xi3Var.y();
                break;
        }
    }
}
