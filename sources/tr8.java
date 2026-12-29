// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class tr8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ as8 b;

    public /* synthetic */ tr8(as8 as8Var, byte b) {
        this.a = b;
        this.b = as8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        as8 as8Var = this.b;
        switch (b) {
            case 0:
                as8Var.V.setTranslationY(0.0f);
                break;
            case 1:
                as8Var.V.setTranslationY(0.0f);
                break;
            default:
                as8Var.V.setTranslationY(0.0f);
                as8Var.v0();
                break;
        }
    }
}
