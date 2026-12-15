// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class bn8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn8 b;

    public /* synthetic */ bn8(cn8 cn8Var, byte b) {
        this.a = b;
        this.b = cn8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cn8 cn8Var = this.b;
        switch (b) {
            case 0:
                cn8Var.h = false;
                cn8Var.a = cn8Var.c;
                cn8Var.invalidate();
                int i = cn8Var.K;
                if (i >= 0) {
                    cn8Var.b(i);
                    cn8Var.K = -1;
                    break;
                }
                break;
            default:
                cn8Var.n = false;
                cn8Var.h = false;
                cn8Var.invalidate();
                int i2 = cn8Var.K;
                if (i2 >= 0) {
                    cn8Var.b(i2);
                    cn8Var.K = -1;
                }
                cn8Var.a();
                break;
        }
    }
}
