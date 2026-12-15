// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class kac extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sac b;

    public /* synthetic */ kac(sac sacVar, byte b) {
        this.a = b;
        this.b = sacVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sac sacVar = this.b;
        switch (b) {
            case 0:
                if (sacVar.b0 == animator) {
                    sacVar.b0 = null;
                    break;
                }
                break;
            case 1:
                if (sacVar.k0 == animator) {
                    sacVar.k0 = null;
                }
                sacVar.b(1.0f);
                break;
            default:
                if (sacVar.K == animator) {
                    sacVar.K = null;
                    break;
                }
                break;
        }
    }
}
