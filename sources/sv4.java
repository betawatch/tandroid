// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sv4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vv4 b;

    public /* synthetic */ sv4(vv4 vv4Var, byte b) {
        this.a = b;
        this.b = vv4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vv4 vv4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                vv4Var.b.d = 0.0f;
                vv4Var.h0 = null;
                vv4Var.j(vv4Var.P);
                break;
            case 1:
                super.onAnimationEnd(animator);
                vv4Var.b.d = 0.0f;
                vv4Var.h0 = null;
                vv4Var.j(vv4Var.P);
                break;
            case 2:
                super.onAnimationEnd(animator);
                vv4Var.b.d = 0.0f;
                vv4Var.h0 = null;
                vv4Var.j(vv4Var.P);
                break;
            default:
                super.onAnimationEnd(animator);
                vv4Var.b.d = 0.0f;
                vv4Var.h0 = null;
                vv4Var.j(vv4Var.P);
                break;
        }
    }
}
