// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class f78 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q78 b;

    public /* synthetic */ f78(q78 q78Var, byte b) {
        this.a = b;
        this.b = q78Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q78 q78Var = this.b;
        switch (b) {
            case 0:
                q78Var.H1 = 0.0f;
                q78Var.F1.setAlpha(1.0f);
                q78Var.F1.setVisibility(8);
                q78Var.F1.k();
                break;
            case 1:
                q78Var.Z1.setTranslationY(0.0f);
                break;
            default:
                q78Var.c2 = false;
                q78Var.Z1.setTranslationY(0.0f);
                q78Var.n0();
                break;
        }
    }
}
