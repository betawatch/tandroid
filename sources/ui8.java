// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ui8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vi8 b;

    public /* synthetic */ ui8(vi8 vi8Var, byte b) {
        this.a = b;
        this.b = vi8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vi8 vi8Var = this.b;
        switch (b) {
            case 0:
                vi8Var.h = false;
                vi8Var.a = vi8Var.c;
                vi8Var.invalidate();
                int i = vi8Var.K;
                if (i >= 0) {
                    vi8Var.b(i);
                    vi8Var.K = -1;
                    break;
                }
                break;
            default:
                vi8Var.n = false;
                vi8Var.h = false;
                vi8Var.invalidate();
                int i2 = vi8Var.K;
                if (i2 >= 0) {
                    vi8Var.b(i2);
                    vi8Var.K = -1;
                }
                vi8Var.a();
                break;
        }
    }
}
