// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class t4d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u4d b;

    public /* synthetic */ t4d(u4d u4dVar, byte b) {
        this.a = b;
        this.b = u4dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        u4d u4dVar = this.b;
        switch (b) {
            case 0:
                u4dVar.E = null;
                break;
            default:
                u4dVar.E = null;
                break;
        }
    }
}
