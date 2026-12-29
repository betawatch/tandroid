// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ri3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yi3 b;

    public /* synthetic */ ri3(yi3 yi3Var, byte b) {
        this.a = b;
        this.b = yi3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yi3 yi3Var = this.b;
        switch (b) {
            case 0:
                yi3Var.Z3 = 1.0f;
                yi3Var.c4 = null;
                yi3Var.d4 = null;
                yi3Var.e4 = null;
                yi3Var.invalidate();
                break;
            case 1:
                yi3Var.a4 = 1.0f;
                yi3Var.invalidate();
                break;
            default:
                int i = (yi3Var.W2 ? 1 : 0) + (yi3Var.U2 ? 2 : 0) + (yi3Var.V2 ? 4 : 0);
                int i2 = yi3Var.z4;
                if (i2 != i) {
                    yi3Var.D(i2, i);
                } else {
                    yi3Var.D4 = false;
                    yi3Var.B4 = i2;
                }
                yi3Var.invalidate();
                break;
        }
    }
}
