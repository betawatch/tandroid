// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ddc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ldc b;

    public /* synthetic */ ddc(ldc ldcVar, byte b) {
        this.a = b;
        this.b = ldcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ldc ldcVar = this.b;
        switch (b) {
            case 0:
                if (ldcVar.b0 == animator) {
                    ldcVar.b0 = null;
                    break;
                }
                break;
            case 1:
                if (ldcVar.k0 == animator) {
                    ldcVar.k0 = null;
                }
                ldcVar.b(1.0f);
                break;
            default:
                if (ldcVar.K == animator) {
                    ldcVar.K = null;
                    break;
                }
                break;
        }
    }
}
