// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class r2d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s2d b;

    public /* synthetic */ r2d(s2d s2dVar, byte b) {
        this.a = b;
        this.b = s2dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s2d s2dVar = this.b;
        switch (b) {
            case 0:
                s2dVar.E = null;
                break;
            default:
                s2dVar.E = null;
                break;
        }
    }
}
