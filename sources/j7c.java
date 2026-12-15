// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class j7c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n7c b;

    public /* synthetic */ j7c(n7c n7cVar, byte b) {
        this.a = b;
        this.b = n7cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        n7c n7cVar = this.b;
        switch (b) {
            case 0:
                n7cVar.w = 0;
                n7cVar.n.setVisibility(8);
                break;
            case 1:
                n7cVar.w = 0;
                break;
            default:
                n7cVar.G.setVisibility(8);
                break;
        }
    }
}
