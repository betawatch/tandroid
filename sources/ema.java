// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ema extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eoa b;

    public /* synthetic */ ema(eoa eoaVar, byte b) {
        this.a = b;
        this.b = eoaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        eoa eoaVar = this.b;
        switch (b) {
            case 0:
                eoaVar.O0 = null;
                break;
            default:
                r7 r7Var = eoaVar.q0;
                eoaVar.i1 = null;
                boolean z = eoaVar.l1;
                zma[] zmaVarArr = eoaVar.n0;
                if (z) {
                    zmaVarArr[1].setVisibility(8);
                    if (r7Var == null || eoaVar.q()) {
                        eoaVar.r0 = eoaVar.V(0.0f);
                        eoaVar.K1(0.0f);
                    } else {
                        eoaVar.setSearchItemVisibility(eoaVar.s0() ? 8 : 4);
                        eoaVar.r0 = 0.0f;
                    }
                    eoaVar.G1(false);
                    eoaVar.A0 = (byte) 0;
                } else {
                    zma zmaVar = zmaVarArr[0];
                    zmaVarArr[0] = zmaVarArr[1];
                    zmaVarArr[1] = zmaVar;
                    zmaVar.setVisibility(8);
                    if (r7Var != null && eoaVar.A0 == 2) {
                        eoaVar.setSearchItemVisibility(eoaVar.s0() ? 8 : 4);
                    }
                    eoaVar.A0 = (byte) 0;
                    eoaVar.g1(1.0f, zmaVarArr[0].F);
                    eoaVar.S0();
                    eoaVar.q1();
                }
                eoaVar.j1 = false;
                eoaVar.B1 = false;
                eoaVar.A1 = false;
                eoaVar.setHeaderEnabled(true);
                eoaVar.L0.setEnabled(true);
                break;
        }
    }
}
