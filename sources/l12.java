// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class l12 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ v12 c;

    public /* synthetic */ l12(v12 v12Var, boolean z, byte b) {
        this.a = b;
        this.c = v12Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int M;
        byte b = this.a;
        boolean z = this.b;
        v12 v12Var = this.c;
        switch (b) {
            case 0:
                w22 w22Var = v12Var.e;
                if (z) {
                    w22Var.B2.setVisibility(8);
                    M = ol.M(36.0f);
                } else {
                    w22Var.I2.setVisibility(8);
                    M = 0;
                }
                for (int i = 0; i < w22Var.G1.size(); i++) {
                    ((r32) w22Var.G1.valueAt(i)).setMeasureOffsetY(M);
                }
                if (v12Var.a == animator) {
                    v12Var.a = null;
                    break;
                }
                break;
            default:
                w22 w22Var2 = v12Var.e;
                w22Var2.F2 = z;
                if (!z) {
                    w22Var2.G2.setVisibility(8);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                w22 w22Var = this.c.e;
                if (this.b) {
                    w22Var.I2.setAlpha(0.0f);
                    w22Var.I2.setVisibility(0);
                    int M = ol.M(36.0f);
                    for (int i = 0; i < w22Var.G1.size(); i++) {
                        ((r32) w22Var.G1.valueAt(i)).setMeasureOffsetY(M);
                    }
                    break;
                } else {
                    w22Var.B2.setAlpha(0.0f);
                    w22Var.B2.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
