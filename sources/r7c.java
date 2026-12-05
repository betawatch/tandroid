// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class r7c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z7c b;

    public /* synthetic */ r7c(z7c z7cVar, byte b) {
        this.a = b;
        this.b = z7cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z7c z7cVar = this.b;
        switch (b) {
            case 0:
                if (z7cVar.b0 == animator) {
                    z7cVar.b0 = null;
                    break;
                }
                break;
            case 1:
                if (z7cVar.k0 == animator) {
                    z7cVar.k0 = null;
                }
                z7cVar.b(1.0f);
                break;
            default:
                if (z7cVar.K == animator) {
                    z7cVar.K = null;
                    break;
                }
                break;
        }
    }
}
