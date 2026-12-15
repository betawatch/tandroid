// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class dn8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ en8 b;

    public /* synthetic */ dn8(en8 en8Var, byte b) {
        this.a = b;
        this.b = en8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        en8 en8Var = this.b;
        switch (b) {
            case 0:
                en8Var.h = false;
                en8Var.a = en8Var.c;
                en8Var.invalidate();
                int i = en8Var.K;
                if (i >= 0) {
                    en8Var.b(i);
                    en8Var.K = -1;
                    break;
                }
                break;
            default:
                en8Var.n = false;
                en8Var.h = false;
                en8Var.invalidate();
                int i2 = en8Var.K;
                if (i2 >= 0) {
                    en8Var.b(i2);
                    en8Var.K = -1;
                }
                en8Var.a();
                break;
        }
    }
}
