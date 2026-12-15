// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class a56 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j56 b;

    public /* synthetic */ a56(j56 j56Var, byte b) {
        this.a = b;
        this.b = j56Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j56 j56Var = this.b;
        switch (b) {
            case 0:
                j56Var.K1.setTranslationY(0.0f);
                break;
            default:
                j56Var.N1 = false;
                j56Var.K1.setTranslationY(0.0f);
                j56Var.d0();
                break;
        }
    }
}
