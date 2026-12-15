// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pn3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eh9 b;
    public final /* synthetic */ ki3 c;
    public final /* synthetic */ nk3 d;

    public /* synthetic */ pn3(nk3 nk3Var, eh9 eh9Var, ki3 ki3Var, byte b) {
        this.a = b;
        this.d = nk3Var;
        this.b = eh9Var;
        this.c = ki3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        eh9 eh9Var = this.b;
        nk3 nk3Var = this.d;
        ki3 ki3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                ki3Var.setClipProgress(0.0f);
                ki3Var.setElevation(0.0f);
                nk3Var.d(eh9Var);
                nk3Var.x.remove(eh9Var);
                nk3Var.A();
                break;
            default:
                animator.removeAllListeners();
                ki3Var.setClipProgress(0.0f);
                ki3Var.setElevation(0.0f);
                nk3Var.d(eh9Var);
                nk3Var.x.remove(eh9Var);
                nk3Var.A();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        nk3 nk3Var = this.d;
        switch (b) {
            case 0:
                nk3Var.y();
                break;
            default:
                nk3Var.y();
                break;
        }
    }
}
