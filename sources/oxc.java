// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class oxc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qxc b;

    public /* synthetic */ oxc(qxc qxcVar, byte b) {
        this.a = b;
        this.b = qxcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qxc qxcVar = this.b;
        switch (b) {
            case 0:
                qxcVar.r = 0;
                qxcVar.invalidate();
                break;
            default:
                qxcVar.s = 0;
                qxcVar.invalidate();
                break;
        }
    }
}
