// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class q12 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ a22 c;

    public /* synthetic */ q12(a22 a22Var, boolean z, byte b) {
        this.a = b;
        this.c = a22Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int M;
        byte b = this.a;
        boolean z = this.b;
        a22 a22Var = this.c;
        switch (b) {
            case 0:
                b32 b32Var = a22Var.e;
                if (z) {
                    b32Var.B2.setVisibility(8);
                    M = am.M(36.0f);
                } else {
                    b32Var.I2.setVisibility(8);
                    M = 0;
                }
                for (int i = 0; i < b32Var.G1.size(); i++) {
                    ((w32) b32Var.G1.valueAt(i)).setMeasureOffsetY(M);
                }
                if (a22Var.a == animator) {
                    a22Var.a = null;
                    break;
                }
                break;
            default:
                b32 b32Var2 = a22Var.e;
                b32Var2.F2 = z;
                if (!z) {
                    b32Var2.G2.setVisibility(8);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                b32 b32Var = this.c.e;
                if (this.b) {
                    b32Var.I2.setAlpha(0.0f);
                    b32Var.I2.setVisibility(0);
                    int M = am.M(36.0f);
                    for (int i = 0; i < b32Var.G1.size(); i++) {
                        ((w32) b32Var.G1.valueAt(i)).setMeasureOffsetY(M);
                    }
                    break;
                } else {
                    b32Var.B2.setAlpha(0.0f);
                    b32Var.B2.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
