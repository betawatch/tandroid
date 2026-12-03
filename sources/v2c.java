// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class v2c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z2c b;

    public /* synthetic */ v2c(z2c z2cVar, byte b) {
        this.a = b;
        this.b = z2cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z2c z2cVar = this.b;
        switch (b) {
            case 0:
                z2cVar.w = 0;
                z2cVar.n.setVisibility(8);
                break;
            case 1:
                z2cVar.w = 0;
                break;
            default:
                z2cVar.G.setVisibility(8);
                break;
        }
    }
}
