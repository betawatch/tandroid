// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nl3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ul3 b;

    public /* synthetic */ nl3(ul3 ul3Var, byte b) {
        this.a = b;
        this.b = ul3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ul3 ul3Var = this.b;
        switch (b) {
            case 0:
                ul3Var.Z3 = 1.0f;
                ul3Var.c4 = null;
                ul3Var.d4 = null;
                ul3Var.e4 = null;
                ul3Var.invalidate();
                break;
            case 1:
                ul3Var.a4 = 1.0f;
                ul3Var.invalidate();
                break;
            default:
                int i = (ul3Var.W2 ? 1 : 0) + (ul3Var.U2 ? 2 : 0) + (ul3Var.V2 ? 4 : 0);
                int i2 = ul3Var.z4;
                if (i2 != i) {
                    ul3Var.B(i2, i);
                } else {
                    ul3Var.D4 = false;
                    ul3Var.B4 = i2;
                }
                ul3Var.invalidate();
                break;
        }
    }
}
