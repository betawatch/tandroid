// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rg8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sg8 b;

    public /* synthetic */ rg8(sg8 sg8Var, byte b) {
        this.a = b;
        this.b = sg8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sg8 sg8Var = this.b;
        switch (b) {
            case 0:
                sg8Var.h = false;
                sg8Var.a = sg8Var.c;
                sg8Var.invalidate();
                int i = sg8Var.K;
                if (i >= 0) {
                    sg8Var.b(i);
                    sg8Var.K = -1;
                    break;
                }
                break;
            default:
                sg8Var.n = false;
                sg8Var.h = false;
                sg8Var.invalidate();
                int i2 = sg8Var.K;
                if (i2 >= 0) {
                    sg8Var.b(i2);
                    sg8Var.K = -1;
                }
                sg8Var.a();
                break;
        }
    }
}
