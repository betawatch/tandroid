// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class rqa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tsa b;

    public /* synthetic */ rqa(tsa tsaVar, byte b) {
        this.a = b;
        this.b = tsaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tsa tsaVar = this.b;
        switch (b) {
            case 0:
                tsaVar.O0 = null;
                break;
            default:
                t7 t7Var = tsaVar.q0;
                tsaVar.i1 = null;
                boolean z = tsaVar.l1;
                nra[] nraVarArr = tsaVar.n0;
                if (z) {
                    nraVarArr[1].setVisibility(8);
                    if (t7Var == null || tsaVar.s()) {
                        tsaVar.r0 = tsaVar.X(0.0f);
                        tsaVar.P1(0.0f);
                    } else {
                        tsaVar.setSearchItemVisibility(tsaVar.w0() ? 8 : 4);
                        tsaVar.r0 = 0.0f;
                    }
                    tsaVar.L1(false);
                    tsaVar.A0 = (byte) 0;
                } else {
                    nra nraVar = nraVarArr[0];
                    nraVarArr[0] = nraVarArr[1];
                    nraVarArr[1] = nraVar;
                    nraVar.setVisibility(8);
                    if (t7Var != null && tsaVar.A0 == 2) {
                        tsaVar.setSearchItemVisibility(tsaVar.w0() ? 8 : 4);
                    }
                    tsaVar.A0 = (byte) 0;
                    tsaVar.k1(1.0f, nraVarArr[0].F);
                    tsaVar.W0();
                    tsaVar.u1();
                }
                tsaVar.j1 = false;
                tsaVar.B1 = false;
                tsaVar.A1 = false;
                tsaVar.setHeaderEnabled(true);
                tsaVar.L0.setEnabled(true);
                break;
        }
    }
}
