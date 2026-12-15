// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class m34 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ p54 c;

    public /* synthetic */ m34(p54 p54Var, boolean z, byte b) {
        this.a = b;
        this.c = p54Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p54 p54Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    p54Var.y.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    p54Var.E.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
