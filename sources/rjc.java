// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rjc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zjc b;

    public /* synthetic */ rjc(zjc zjcVar, byte b) {
        this.a = b;
        this.b = zjcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zjc zjcVar = this.b;
        switch (b) {
            case 0:
                if (zjcVar.e0 == animator) {
                    zjcVar.e0 = null;
                    break;
                }
                break;
            case 1:
                if (zjcVar.n0 == animator) {
                    zjcVar.n0 = null;
                }
                zjcVar.b(1.0f);
                break;
            default:
                if (zjcVar.N == animator) {
                    zjcVar.N = null;
                    break;
                }
                break;
        }
    }
}
