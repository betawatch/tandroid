// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class lxc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nxc b;

    public /* synthetic */ lxc(nxc nxcVar, byte b) {
        this.a = b;
        this.b = nxcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nxc nxcVar = this.b;
        switch (b) {
            case 0:
                nxcVar.r = 0;
                nxcVar.invalidate();
                break;
            default:
                nxcVar.s = 0;
                nxcVar.invalidate();
                break;
        }
    }
}
