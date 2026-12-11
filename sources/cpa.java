// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cpa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ era b;

    public /* synthetic */ cpa(era eraVar, byte b) {
        this.a = b;
        this.b = eraVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        era eraVar = this.b;
        switch (b) {
            case 0:
                eraVar.O0 = null;
                break;
            default:
                t7 t7Var = eraVar.q0;
                eraVar.i1 = null;
                boolean z = eraVar.l1;
                ypa[] ypaVarArr = eraVar.n0;
                if (z) {
                    ypaVarArr[1].setVisibility(8);
                    if (t7Var == null || eraVar.r()) {
                        eraVar.r0 = eraVar.X(0.0f);
                        eraVar.P1(0.0f);
                    } else {
                        eraVar.setSearchItemVisibility(eraVar.w0() ? 8 : 4);
                        eraVar.r0 = 0.0f;
                    }
                    eraVar.L1(false);
                    eraVar.A0 = (byte) 0;
                } else {
                    ypa ypaVar = ypaVarArr[0];
                    ypaVarArr[0] = ypaVarArr[1];
                    ypaVarArr[1] = ypaVar;
                    ypaVar.setVisibility(8);
                    if (t7Var != null && eraVar.A0 == 2) {
                        eraVar.setSearchItemVisibility(eraVar.w0() ? 8 : 4);
                    }
                    eraVar.A0 = (byte) 0;
                    eraVar.k1(1.0f, ypaVarArr[0].F);
                    eraVar.W0();
                    eraVar.u1();
                }
                eraVar.j1 = false;
                eraVar.B1 = false;
                eraVar.A1 = false;
                eraVar.setHeaderEnabled(true);
                eraVar.L0.setEnabled(true);
                break;
        }
    }
}
