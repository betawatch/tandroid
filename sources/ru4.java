// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ru4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ su4 b;

    public /* synthetic */ ru4(su4 su4Var, byte b) {
        this.a = b;
        this.b = su4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        su4 su4Var = this.b;
        switch (b) {
            case 0:
                uv7.f(su4Var.r.a).j(su4Var.f);
                su4Var.requestLayout();
                break;
            default:
                su4Var.d = null;
                su4Var.a = null;
                su4Var.b = false;
                break;
        }
    }
}
