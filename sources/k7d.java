// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class k7d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l7d b;

    public /* synthetic */ k7d(l7d l7dVar, byte b) {
        this.a = b;
        this.b = l7dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l7d l7dVar = this.b;
        switch (b) {
            case 0:
                l7dVar.E = null;
                break;
            default:
                l7dVar.E = null;
                break;
        }
    }
}
