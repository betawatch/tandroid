// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class i9b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ k9b c;

    public /* synthetic */ i9b(k9b k9bVar, boolean z, byte b) {
        this.a = b;
        this.c = k9bVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k9b k9bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    k9bVar.h.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    k9bVar.y.setVisibility(4);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        k9b k9bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    k9bVar.h.setVisibility(0);
                    break;
                }
                break;
            default:
                if (z) {
                    k9bVar.y.setVisibility(0);
                    break;
                }
                break;
        }
    }
}
