// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sa5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vb5 b;

    public /* synthetic */ sa5(vb5 vb5Var, byte b) {
        this.a = b;
        this.b = vb5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vb5 vb5Var = this.b;
        switch (b) {
            case 0:
                vb5Var.P2 = null;
                break;
            case 1:
                vb5Var.N1.setVisibility(4);
                vb5Var.O1.setVisibility(4);
                vb5Var.M1.setVisibility(4);
                break;
            default:
                vb5Var.Z1 = null;
                break;
        }
    }
}
