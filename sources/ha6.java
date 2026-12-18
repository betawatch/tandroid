// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ha6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ra6 b;

    public /* synthetic */ ha6(ra6 ra6Var, byte b) {
        this.a = b;
        this.b = ra6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ra6 ra6Var = this.b;
        switch (b) {
            case 0:
                ra6Var.N1.setTranslationY(0.0f);
                break;
            default:
                ra6Var.Q1 = false;
                ra6Var.N1.setTranslationY(0.0f);
                ra6Var.d0();
                break;
        }
    }
}
