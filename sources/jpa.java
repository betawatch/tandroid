// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jpa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kra b;

    public /* synthetic */ jpa(kra kraVar, byte b) {
        this.a = b;
        this.b = kraVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kra kraVar = this.b;
        switch (b) {
            case 0:
                kraVar.O0 = null;
                break;
            default:
                t7 t7Var = kraVar.q0;
                kraVar.i1 = null;
                boolean z = kraVar.l1;
                eqa[] eqaVarArr = kraVar.n0;
                if (z) {
                    eqaVarArr[1].setVisibility(8);
                    if (t7Var == null || kraVar.s()) {
                        kraVar.r0 = kraVar.X(0.0f);
                        kraVar.P1(0.0f);
                    } else {
                        kraVar.setSearchItemVisibility(kraVar.w0() ? 8 : 4);
                        kraVar.r0 = 0.0f;
                    }
                    kraVar.L1(false);
                    kraVar.A0 = (byte) 0;
                } else {
                    eqa eqaVar = eqaVarArr[0];
                    eqaVarArr[0] = eqaVarArr[1];
                    eqaVarArr[1] = eqaVar;
                    eqaVar.setVisibility(8);
                    if (t7Var != null && kraVar.A0 == 2) {
                        kraVar.setSearchItemVisibility(kraVar.w0() ? 8 : 4);
                    }
                    kraVar.A0 = (byte) 0;
                    kraVar.k1(1.0f, eqaVarArr[0].F);
                    kraVar.W0();
                    kraVar.u1();
                }
                kraVar.j1 = false;
                kraVar.B1 = false;
                kraVar.A1 = false;
                kraVar.setHeaderEnabled(true);
                kraVar.L0.setEnabled(true);
                break;
        }
    }
}
