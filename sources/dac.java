// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class dac extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lac b;

    public /* synthetic */ dac(lac lacVar, byte b) {
        this.a = b;
        this.b = lacVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lac lacVar = this.b;
        switch (b) {
            case 0:
                if (lacVar.b0 == animator) {
                    lacVar.b0 = null;
                    break;
                }
                break;
            case 1:
                if (lacVar.k0 == animator) {
                    lacVar.k0 = null;
                }
                lacVar.b(1.0f);
                break;
            default:
                if (lacVar.K == animator) {
                    lacVar.K = null;
                    break;
                }
                break;
        }
    }
}
