// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ah3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hh3 b;

    public /* synthetic */ ah3(hh3 hh3Var, byte b) {
        this.a = b;
        this.b = hh3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hh3 hh3Var = this.b;
        switch (b) {
            case 0:
                hh3Var.Z3 = 1.0f;
                hh3Var.c4 = null;
                hh3Var.d4 = null;
                hh3Var.e4 = null;
                hh3Var.invalidate();
                break;
            case 1:
                hh3Var.a4 = 1.0f;
                hh3Var.invalidate();
                break;
            default:
                int i = (hh3Var.W2 ? 1 : 0) + (hh3Var.U2 ? 2 : 0) + (hh3Var.V2 ? 4 : 0);
                int i2 = hh3Var.z4;
                if (i2 != i) {
                    hh3Var.B(i2, i);
                } else {
                    hh3Var.D4 = false;
                    hh3Var.B4 = i2;
                }
                hh3Var.invalidate();
                break;
        }
    }
}
