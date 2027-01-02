// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ck8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk8 b;

    public /* synthetic */ ck8(gk8 gk8Var, byte b) {
        this.a = b;
        this.b = gk8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gk8 gk8Var = this.b;
        switch (b) {
            case 0:
                gk8Var.V.setTranslationY(0.0f);
                break;
            case 1:
                gk8Var.V.setTranslationY(0.0f);
                break;
            default:
                gk8Var.V.setTranslationY(0.0f);
                gk8Var.v0();
                break;
        }
    }
}
