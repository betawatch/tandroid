// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class j7b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ l7b c;

    public /* synthetic */ j7b(l7b l7bVar, boolean z, byte b) {
        this.a = b;
        this.c = l7bVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l7b l7bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    l7bVar.h.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    l7bVar.y.setVisibility(4);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        l7b l7bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    l7bVar.h.setVisibility(0);
                    break;
                }
                break;
            default:
                if (z) {
                    l7bVar.y.setVisibility(0);
                    break;
                }
                break;
        }
    }
}
