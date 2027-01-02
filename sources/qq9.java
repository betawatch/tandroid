// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qq9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vq9 b;

    public /* synthetic */ qq9(vq9 vq9Var, byte b) {
        this.a = b;
        this.b = vq9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vq9 vq9Var = this.b;
        switch (b) {
            case 0:
                vq9Var.b0 = null;
                break;
            case 1:
                vq9Var.Y = null;
                break;
            default:
                vq9Var.s0 = null;
                break;
        }
    }
}
