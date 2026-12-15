// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                uv7.f(ilc.t0).d(new ll4(this, (byte) 7));
                break;
            default:
                uv7.f(ilc.t0).d(new ll4(this, (byte) 8));
                break;
        }
    }
}
