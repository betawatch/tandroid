// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class k5c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s5c b;

    public /* synthetic */ k5c(s5c s5cVar, byte b) {
        this.a = b;
        this.b = s5cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s5c s5cVar = this.b;
        switch (b) {
            case 0:
                if (s5cVar.b0 == animator) {
                    s5cVar.b0 = null;
                    break;
                }
                break;
            case 1:
                if (s5cVar.k0 == animator) {
                    s5cVar.k0 = null;
                }
                s5cVar.b(1.0f);
                break;
            default:
                if (s5cVar.K == animator) {
                    s5cVar.K = null;
                    break;
                }
                break;
        }
    }
}
