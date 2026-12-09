// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class r8c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z8c b;

    public /* synthetic */ r8c(z8c z8cVar, byte b) {
        this.a = b;
        this.b = z8cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z8c z8cVar = this.b;
        switch (b) {
            case 0:
                if (z8cVar.b0 == animator) {
                    z8cVar.b0 = null;
                    break;
                }
                break;
            case 1:
                if (z8cVar.k0 == animator) {
                    z8cVar.k0 = null;
                }
                z8cVar.b(1.0f);
                break;
            default:
                if (z8cVar.K == animator) {
                    z8cVar.K = null;
                    break;
                }
                break;
        }
    }
}
