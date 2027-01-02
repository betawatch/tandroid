// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class g08 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q08 b;

    public /* synthetic */ g08(q08 q08Var, byte b) {
        this.a = b;
        this.b = q08Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q08 q08Var = this.b;
        switch (b) {
            case 0:
                q08Var.H1 = 0.0f;
                q08Var.F1.setAlpha(1.0f);
                q08Var.F1.setVisibility(8);
                q08Var.F1.k();
                break;
            case 1:
                q08Var.Z1.setTranslationY(0.0f);
                break;
            default:
                q08Var.c2 = false;
                q08Var.Z1.setTranslationY(0.0f);
                q08Var.n0();
                break;
        }
    }
}
