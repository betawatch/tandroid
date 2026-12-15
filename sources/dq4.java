// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class dq4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hq4 b;

    public /* synthetic */ dq4(hq4 hq4Var, byte b) {
        this.a = b;
        this.b = hq4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                sv7.f(glc.t0).d(new ll4(this, (byte) 7));
                break;
            default:
                sv7.f(glc.t0).d(new ll4(this, (byte) 8));
                break;
        }
    }
}
