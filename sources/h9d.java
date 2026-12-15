// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class h9d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i9d b;

    public /* synthetic */ h9d(i9d i9dVar, byte b) {
        this.a = b;
        this.b = i9dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i9d i9dVar = this.b;
        switch (b) {
            case 0:
                i9dVar.E = null;
                break;
            default:
                i9dVar.E = null;
                break;
        }
    }
}
