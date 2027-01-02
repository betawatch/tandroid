// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class e62 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s62 b;

    public /* synthetic */ e62(s62 s62Var, byte b) {
        this.a = b;
        this.b = s62Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s62 s62Var = this.b;
        switch (b) {
            case 0:
                s62Var.T.setTranslationY(0.0f);
                break;
            case 1:
                s62Var.T.setTranslationY(0.0f);
                break;
            default:
                s62Var.u1 = false;
                s62Var.T.setTranslationY(0.0f);
                s62Var.p0();
                break;
        }
    }
}
