// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hm8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ im8 b;

    public /* synthetic */ hm8(im8 im8Var, byte b) {
        this.a = b;
        this.b = im8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        im8 im8Var = this.b;
        switch (b) {
            case 0:
                im8Var.h = false;
                im8Var.a = im8Var.c;
                im8Var.invalidate();
                int i = im8Var.K;
                if (i >= 0) {
                    im8Var.b(i);
                    im8Var.K = -1;
                    break;
                }
                break;
            default:
                im8Var.n = false;
                im8Var.h = false;
                im8Var.invalidate();
                int i2 = im8Var.K;
                if (i2 >= 0) {
                    im8Var.b(i2);
                    im8Var.K = -1;
                }
                im8Var.a();
                break;
        }
    }
}
