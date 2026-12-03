// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class sma extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ toa b;

    public /* synthetic */ sma(toa toaVar, byte b) {
        this.a = b;
        this.b = toaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        toa toaVar = this.b;
        switch (b) {
            case 0:
                toaVar.O0 = null;
                break;
            default:
                r7 r7Var = toaVar.q0;
                toaVar.i1 = null;
                boolean z = toaVar.l1;
                nna[] nnaVarArr = toaVar.n0;
                if (z) {
                    nnaVarArr[1].setVisibility(8);
                    if (r7Var == null || toaVar.q()) {
                        toaVar.r0 = toaVar.V(0.0f);
                        toaVar.K1(0.0f);
                    } else {
                        toaVar.setSearchItemVisibility(toaVar.s0() ? 8 : 4);
                        toaVar.r0 = 0.0f;
                    }
                    toaVar.G1(false);
                    toaVar.A0 = (byte) 0;
                } else {
                    nna nnaVar = nnaVarArr[0];
                    nnaVarArr[0] = nnaVarArr[1];
                    nnaVarArr[1] = nnaVar;
                    nnaVar.setVisibility(8);
                    if (r7Var != null && toaVar.A0 == 2) {
                        toaVar.setSearchItemVisibility(toaVar.s0() ? 8 : 4);
                    }
                    toaVar.A0 = (byte) 0;
                    toaVar.g1(1.0f, nnaVarArr[0].F);
                    toaVar.S0();
                    toaVar.q1();
                }
                toaVar.j1 = false;
                toaVar.B1 = false;
                toaVar.A1 = false;
                toaVar.setHeaderEnabled(true);
                toaVar.L0.setEnabled(true);
                break;
        }
    }
}
