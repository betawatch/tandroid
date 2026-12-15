// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ia6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ja6 b;
    public final /* synthetic */ ka6 c;

    public /* synthetic */ ia6(ka6 ka6Var, ja6 ja6Var, byte b) {
        this.a = b;
        this.c = ka6Var;
        this.b = ja6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ka6 ka6Var = this.c;
        ja6 ja6Var = this.b;
        switch (b) {
            case 0:
                ja6Var.f = null;
                ka6Var.a();
                break;
            default:
                ja6Var.f = null;
                ka6Var.a();
                break;
        }
    }
}
