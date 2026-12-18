// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dq3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ co9 b;
    public final /* synthetic */ yk3 c;
    public final /* synthetic */ an3 d;

    public /* synthetic */ dq3(an3 an3Var, co9 co9Var, yk3 yk3Var, byte b) {
        this.a = b;
        this.d = an3Var;
        this.b = co9Var;
        this.c = yk3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        co9 co9Var = this.b;
        an3 an3Var = this.d;
        yk3 yk3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                yk3Var.setClipProgress(0.0f);
                yk3Var.setElevation(0.0f);
                an3Var.d(co9Var);
                an3Var.x.remove(co9Var);
                an3Var.A();
                break;
            default:
                animator.removeAllListeners();
                yk3Var.setClipProgress(0.0f);
                yk3Var.setElevation(0.0f);
                an3Var.d(co9Var);
                an3Var.x.remove(co9Var);
                an3Var.A();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        an3 an3Var = this.d;
        switch (b) {
            case 0:
                an3Var.y();
                break;
            default:
                an3Var.y();
                break;
        }
    }
}
