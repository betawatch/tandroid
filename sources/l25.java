// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class l25 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o25 b;

    public /* synthetic */ l25(o25 o25Var, byte b) {
        this.a = b;
        this.b = o25Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o25 o25Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                o25Var.b.d = 0.0f;
                o25Var.h0 = null;
                o25Var.j(o25Var.P);
                break;
            case 1:
                super.onAnimationEnd(animator);
                o25Var.b.d = 0.0f;
                o25Var.h0 = null;
                o25Var.j(o25Var.P);
                break;
            case 2:
                super.onAnimationEnd(animator);
                o25Var.b.d = 0.0f;
                o25Var.h0 = null;
                o25Var.j(o25Var.P);
                break;
            default:
                super.onAnimationEnd(animator);
                o25Var.b.d = 0.0f;
                o25Var.h0 = null;
                o25Var.j(o25Var.P);
                break;
        }
    }
}
