// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class i5c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q5c b;

    public /* synthetic */ i5c(q5c q5cVar, byte b) {
        this.a = b;
        this.b = q5cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q5c q5cVar = this.b;
        switch (b) {
            case 0:
                if (q5cVar.b0 == animator) {
                    q5cVar.b0 = null;
                    break;
                }
                break;
            case 1:
                if (q5cVar.k0 == animator) {
                    q5cVar.k0 = null;
                }
                q5cVar.b(1.0f);
                break;
            default:
                if (q5cVar.K == animator) {
                    q5cVar.K = null;
                    break;
                }
                break;
        }
    }
}
