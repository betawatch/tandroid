// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class t2c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u2c b;

    public /* synthetic */ t2c(u2c u2cVar, byte b) {
        this.a = b;
        this.b = u2cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        u2c u2cVar = this.b;
        switch (b) {
            case 0:
                u2cVar.b.s.setVisibility(8);
                break;
            default:
                u2cVar.b.a.setVisibility(8);
                break;
        }
    }
}
