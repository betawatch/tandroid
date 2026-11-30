// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class d4c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l4c b;

    public /* synthetic */ d4c(l4c l4cVar, byte b) {
        this.a = b;
        this.b = l4cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l4c l4cVar = this.b;
        switch (b) {
            case 0:
                if (l4cVar.b0 == animator) {
                    l4cVar.b0 = null;
                    break;
                }
                break;
            case 1:
                if (l4cVar.k0 == animator) {
                    l4cVar.k0 = null;
                }
                l4cVar.b(1.0f);
                break;
            default:
                if (l4cVar.K == animator) {
                    l4cVar.K = null;
                    break;
                }
                break;
        }
    }
}
