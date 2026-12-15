// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class d56 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m56 b;

    public /* synthetic */ d56(m56 m56Var, byte b) {
        this.a = b;
        this.b = m56Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        m56 m56Var = this.b;
        switch (b) {
            case 0:
                m56Var.K1.setTranslationY(0.0f);
                break;
            default:
                m56Var.N1 = false;
                m56Var.K1.setTranslationY(0.0f);
                m56Var.d0();
                break;
        }
    }
}
