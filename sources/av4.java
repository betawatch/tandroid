// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class av4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bv4 b;

    public /* synthetic */ av4(bv4 bv4Var, byte b) {
        this.a = b;
        this.b = bv4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bv4 bv4Var = this.b;
        switch (b) {
            case 0:
                int[] iArr = bv4Var.E;
                bv4Var.y = iArr;
                bv4Var.F = 0.0f;
                bv4Var.b(iArr, 0);
                if (bv4Var.isAttachedToWindow()) {
                    bm.g3(bv4Var.I, 2000L);
                    break;
                }
                break;
            default:
                bv4Var.N = 1.0f;
                bv4Var.invalidate();
                break;
        }
    }
}
