// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bg8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cg8 b;

    public /* synthetic */ bg8(cg8 cg8Var, byte b) {
        this.a = b;
        this.b = cg8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cg8 cg8Var = this.b;
        switch (b) {
            case 0:
                cg8Var.a.n.setVisibility(8);
                break;
            default:
                cg8Var.a.h.setVisibility(8);
                break;
        }
    }
}
