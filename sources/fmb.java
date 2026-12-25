// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fmb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ hmb c;

    public /* synthetic */ fmb(hmb hmbVar, boolean z, byte b) {
        this.a = b;
        this.c = hmbVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hmb hmbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    hmbVar.h.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    hmbVar.y.setVisibility(4);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        hmb hmbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    hmbVar.h.setVisibility(0);
                    break;
                }
                break;
            default:
                if (z) {
                    hmbVar.y.setVisibility(0);
                    break;
                }
                break;
        }
    }
}
