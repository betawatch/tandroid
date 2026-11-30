// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class t6b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u6b b;

    public /* synthetic */ t6b(u6b u6bVar, byte b) {
        this.a = b;
        this.b = u6bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        u6b u6bVar = this.b;
        switch (b) {
            case 0:
                u6bVar.s.setVisibility(8);
                break;
            case 1:
                u6bVar.s.setVisibility(8);
                break;
            default:
                u6bVar.s.setVisibility(8);
                break;
        }
    }
}
