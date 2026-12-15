// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qxc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sxc b;

    public /* synthetic */ qxc(sxc sxcVar, byte b) {
        this.a = b;
        this.b = sxcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sxc sxcVar = this.b;
        switch (b) {
            case 0:
                sxcVar.r = 0;
                sxcVar.invalidate();
                break;
            default:
                sxcVar.s = 0;
                sxcVar.invalidate();
                break;
        }
    }
}
