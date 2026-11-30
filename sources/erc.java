// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class erc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ grc b;

    public /* synthetic */ erc(grc grcVar, byte b) {
        this.a = b;
        this.b = grcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        grc grcVar = this.b;
        switch (b) {
            case 0:
                grcVar.r = 0;
                grcVar.invalidate();
                break;
            default:
                grcVar.s = 0;
                grcVar.invalidate();
                break;
        }
    }
}
