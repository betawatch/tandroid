// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class hn4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ln4 b;

    public /* synthetic */ hn4(ln4 ln4Var, byte b) {
        this.a = b;
        this.b = ln4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                lq7.f(wec.t0).d(new qm4(this, (byte) 4));
                break;
            default:
                lq7.f(wec.t0).d(new qm4(this, (byte) 5));
                break;
        }
    }
}
