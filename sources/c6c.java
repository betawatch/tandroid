// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class c6c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k6c b;

    public /* synthetic */ c6c(k6c k6cVar, byte b) {
        this.a = b;
        this.b = k6cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k6c k6cVar = this.b;
        switch (b) {
            case 0:
                if (k6cVar.b0 == animator) {
                    k6cVar.b0 = null;
                    break;
                }
                break;
            case 1:
                if (k6cVar.k0 == animator) {
                    k6cVar.k0 = null;
                }
                k6cVar.b(1.0f);
                break;
            default:
                if (k6cVar.K == animator) {
                    k6cVar.K = null;
                    break;
                }
                break;
        }
    }
}
