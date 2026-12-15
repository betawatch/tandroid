// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ci3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ji3 b;

    public /* synthetic */ ci3(ji3 ji3Var, byte b) {
        this.a = b;
        this.b = ji3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ji3 ji3Var = this.b;
        switch (b) {
            case 0:
                ji3Var.V3 = 1.0f;
                ji3Var.Y3 = null;
                ji3Var.Z3 = null;
                ji3Var.a4 = null;
                ji3Var.invalidate();
                break;
            case 1:
                ji3Var.W3 = 1.0f;
                ji3Var.invalidate();
                break;
            default:
                int i = (ji3Var.S2 ? 1 : 0) + (ji3Var.Q2 ? 2 : 0) + (ji3Var.R2 ? 4 : 0);
                int i2 = ji3Var.v4;
                if (i2 != i) {
                    ji3Var.H(i2, i);
                } else {
                    ji3Var.z4 = false;
                    ji3Var.x4 = i2;
                }
                ji3Var.invalidate();
                break;
        }
    }
}
