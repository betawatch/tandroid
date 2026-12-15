// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jq8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qq8 b;

    public /* synthetic */ jq8(qq8 qq8Var, byte b) {
        this.a = b;
        this.b = qq8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qq8 qq8Var = this.b;
        switch (b) {
            case 0:
                qq8Var.S.setTranslationY(0.0f);
                break;
            case 1:
                qq8Var.S.setTranslationY(0.0f);
                break;
            default:
                qq8Var.S.setTranslationY(0.0f);
                qq8Var.o0();
                break;
        }
    }
}
