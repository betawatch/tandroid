// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ema extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ foa b;

    public /* synthetic */ ema(foa foaVar, byte b) {
        this.a = b;
        this.b = foaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        foa foaVar = this.b;
        switch (b) {
            case 0:
                foaVar.O0 = null;
                break;
            default:
                r7 r7Var = foaVar.q0;
                foaVar.i1 = null;
                boolean z = foaVar.l1;
                zma[] zmaVarArr = foaVar.n0;
                if (z) {
                    zmaVarArr[1].setVisibility(8);
                    if (r7Var == null || foaVar.q()) {
                        foaVar.r0 = foaVar.V(0.0f);
                        foaVar.K1(0.0f);
                    } else {
                        foaVar.setSearchItemVisibility(foaVar.s0() ? 8 : 4);
                        foaVar.r0 = 0.0f;
                    }
                    foaVar.G1(false);
                    foaVar.A0 = (byte) 0;
                } else {
                    zma zmaVar = zmaVarArr[0];
                    zmaVarArr[0] = zmaVarArr[1];
                    zmaVarArr[1] = zmaVar;
                    zmaVar.setVisibility(8);
                    if (r7Var != null && foaVar.A0 == 2) {
                        foaVar.setSearchItemVisibility(foaVar.s0() ? 8 : 4);
                    }
                    foaVar.A0 = (byte) 0;
                    foaVar.g1(1.0f, zmaVarArr[0].F);
                    foaVar.S0();
                    foaVar.q1();
                }
                foaVar.j1 = false;
                foaVar.B1 = false;
                foaVar.A1 = false;
                foaVar.setHeaderEnabled(true);
                foaVar.L0.setEnabled(true);
                break;
        }
    }
}
