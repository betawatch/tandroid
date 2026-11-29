// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class eqc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gqc b;

    public /* synthetic */ eqc(gqc gqcVar, byte b) {
        this.a = b;
        this.b = gqcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gqc gqcVar = this.b;
        switch (b) {
            case 0:
                gqcVar.r = 0;
                gqcVar.invalidate();
                break;
            default:
                gqcVar.s = 0;
                gqcVar.invalidate();
                break;
        }
    }
}
