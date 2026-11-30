// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gl3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ na9 b;
    public final /* synthetic */ xf3 c;
    public final /* synthetic */ bi3 d;

    public /* synthetic */ gl3(bi3 bi3Var, na9 na9Var, xf3 xf3Var, byte b) {
        this.a = b;
        this.d = bi3Var;
        this.b = na9Var;
        this.c = xf3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        na9 na9Var = this.b;
        bi3 bi3Var = this.d;
        xf3 xf3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                xf3Var.setClipProgress(0.0f);
                xf3Var.setElevation(0.0f);
                bi3Var.d(na9Var);
                bi3Var.x.remove(na9Var);
                bi3Var.A();
                break;
            default:
                animator.removeAllListeners();
                xf3Var.setClipProgress(0.0f);
                xf3Var.setElevation(0.0f);
                bi3Var.d(na9Var);
                bi3Var.x.remove(na9Var);
                bi3Var.A();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        bi3 bi3Var = this.d;
        switch (b) {
            case 0:
                bi3Var.y();
                break;
            default:
                bi3Var.y();
                break;
        }
    }
}
