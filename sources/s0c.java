// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class s0c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t0c b;

    public /* synthetic */ s0c(t0c t0cVar, byte b) {
        this.a = b;
        this.b = t0cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        t0c t0cVar = this.b;
        switch (b) {
            case 0:
                t0cVar.b.s.setVisibility(8);
                break;
            default:
                t0cVar.b.a.setVisibility(8);
                break;
        }
    }
}
