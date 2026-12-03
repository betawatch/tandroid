// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class iw9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ow9 b;

    public /* synthetic */ iw9(ow9 ow9Var, byte b) {
        this.a = b;
        this.b = ow9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ow9 ow9Var = this.b;
        switch (b) {
            case 0:
                ow9Var.Y = null;
                break;
            case 1:
                ow9Var.V = null;
                break;
            default:
                ow9Var.p0 = null;
                break;
        }
    }
}
