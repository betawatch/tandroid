// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class k6b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ m6b c;

    public /* synthetic */ k6b(m6b m6bVar, boolean z, byte b) {
        this.a = b;
        this.c = m6bVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        m6b m6bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    m6bVar.h.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    m6bVar.y.setVisibility(4);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        m6b m6bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    m6bVar.h.setVisibility(0);
                    break;
                }
                break;
            default:
                if (z) {
                    m6bVar.y.setVisibility(0);
                    break;
                }
                break;
        }
    }
}
