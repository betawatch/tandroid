// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class dtc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ftc b;

    public /* synthetic */ dtc(ftc ftcVar, byte b) {
        this.a = b;
        this.b = ftcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ftc ftcVar = this.b;
        switch (b) {
            case 0:
                ftcVar.r = 0;
                ftcVar.invalidate();
                break;
            default:
                ftcVar.s = 0;
                ftcVar.invalidate();
                break;
        }
    }
}
