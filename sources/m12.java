// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class m12 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ w12 c;

    public /* synthetic */ m12(w12 w12Var, boolean z, byte b) {
        this.a = b;
        this.c = w12Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int M;
        byte b = this.a;
        boolean z = this.b;
        w12 w12Var = this.c;
        switch (b) {
            case 0:
                x22 x22Var = w12Var.e;
                if (z) {
                    x22Var.B2.setVisibility(8);
                    M = pl.M(36.0f);
                } else {
                    x22Var.I2.setVisibility(8);
                    M = 0;
                }
                for (int i = 0; i < x22Var.G1.size(); i++) {
                    ((s32) x22Var.G1.valueAt(i)).setMeasureOffsetY(M);
                }
                if (w12Var.a == animator) {
                    w12Var.a = null;
                    break;
                }
                break;
            default:
                x22 x22Var2 = w12Var.e;
                x22Var2.F2 = z;
                if (!z) {
                    x22Var2.G2.setVisibility(8);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                x22 x22Var = this.c.e;
                if (this.b) {
                    x22Var.I2.setAlpha(0.0f);
                    x22Var.I2.setVisibility(0);
                    int M = pl.M(36.0f);
                    for (int i = 0; i < x22Var.G1.size(); i++) {
                        ((s32) x22Var.G1.valueAt(i)).setMeasureOffsetY(M);
                    }
                    break;
                } else {
                    x22Var.B2.setAlpha(0.0f);
                    x22Var.B2.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
