// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fve extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nve b;

    public /* synthetic */ fve(nve nveVar, byte b) {
        this.a = b;
        this.b = nveVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nve nveVar = this.b;
        switch (b) {
            case 0:
                if (nveVar.e0 == animator) {
                    nveVar.e0 = null;
                    break;
                }
                break;
            case 1:
                if (nveVar.n0 == animator) {
                    nveVar.n0 = null;
                }
                nveVar.b(1.0f);
                break;
            default:
                if (nveVar.N == animator) {
                    nveVar.N = null;
                    break;
                }
                break;
        }
    }
}
