// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class h7c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l7c b;

    public /* synthetic */ h7c(l7c l7cVar, byte b) {
        this.a = b;
        this.b = l7cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l7c l7cVar = this.b;
        switch (b) {
            case 0:
                l7cVar.w = 0;
                l7cVar.n.setVisibility(8);
                break;
            case 1:
                l7cVar.w = 0;
                break;
            default:
                l7cVar.G.setVisibility(8);
                break;
        }
    }
}
