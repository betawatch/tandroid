// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class g3c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o3c b;

    public /* synthetic */ g3c(o3c o3cVar, byte b) {
        this.a = b;
        this.b = o3cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o3c o3cVar = this.b;
        switch (b) {
            case 0:
                if (o3cVar.b0 == animator) {
                    o3cVar.b0 = null;
                    break;
                }
                break;
            case 1:
                if (o3cVar.k0 == animator) {
                    o3cVar.k0 = null;
                }
                o3cVar.b(1.0f);
                break;
            default:
                if (o3cVar.K == animator) {
                    o3cVar.K = null;
                    break;
                }
                break;
        }
    }
}
