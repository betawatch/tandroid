// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class pqa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rsa b;

    public /* synthetic */ pqa(rsa rsaVar, byte b) {
        this.a = b;
        this.b = rsaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rsa rsaVar = this.b;
        switch (b) {
            case 0:
                rsaVar.O0 = null;
                break;
            default:
                t7 t7Var = rsaVar.q0;
                rsaVar.i1 = null;
                boolean z = rsaVar.l1;
                lra[] lraVarArr = rsaVar.n0;
                if (z) {
                    lraVarArr[1].setVisibility(8);
                    if (t7Var == null || rsaVar.s()) {
                        rsaVar.r0 = rsaVar.X(0.0f);
                        rsaVar.P1(0.0f);
                    } else {
                        rsaVar.setSearchItemVisibility(rsaVar.w0() ? 8 : 4);
                        rsaVar.r0 = 0.0f;
                    }
                    rsaVar.L1(false);
                    rsaVar.A0 = (byte) 0;
                } else {
                    lra lraVar = lraVarArr[0];
                    lraVarArr[0] = lraVarArr[1];
                    lraVarArr[1] = lraVar;
                    lraVar.setVisibility(8);
                    if (t7Var != null && rsaVar.A0 == 2) {
                        rsaVar.setSearchItemVisibility(rsaVar.w0() ? 8 : 4);
                    }
                    rsaVar.A0 = (byte) 0;
                    rsaVar.k1(1.0f, lraVarArr[0].F);
                    rsaVar.W0();
                    rsaVar.u1();
                }
                rsaVar.j1 = false;
                rsaVar.B1 = false;
                rsaVar.A1 = false;
                rsaVar.setHeaderEnabled(true);
                rsaVar.L0.setEnabled(true);
                break;
        }
    }
}
