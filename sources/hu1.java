// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hu1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gi7 b;

    public /* synthetic */ hu1(gi7 gi7Var, byte b) {
        this.a = b;
        this.b = gi7Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gi7 gi7Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                gi7Var.u(1.0f);
                break;
            default:
                super.onAnimationEnd(animator);
                gi7Var.u(1.0f);
                break;
        }
    }
}
