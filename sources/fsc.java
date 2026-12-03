// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class fsc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gsc b;

    public /* synthetic */ fsc(gsc gscVar, byte b) {
        this.a = b;
        this.b = gscVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gsc gscVar = this.b;
        switch (b) {
            case 0:
                gscVar.b.setVisibility(8);
                break;
            default:
                gscVar.c.setVisibility(8);
                break;
        }
    }
}
