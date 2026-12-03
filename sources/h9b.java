// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class h9b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ j9b c;

    public /* synthetic */ h9b(j9b j9bVar, boolean z, byte b) {
        this.a = b;
        this.c = j9bVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j9b j9bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    j9bVar.h.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    j9bVar.y.setVisibility(4);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        j9b j9bVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    j9bVar.h.setVisibility(0);
                    break;
                }
                break;
            default:
                if (z) {
                    j9bVar.y.setVisibility(0);
                    break;
                }
                break;
        }
    }
}
