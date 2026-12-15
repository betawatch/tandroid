// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class oqa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qsa b;

    public /* synthetic */ oqa(qsa qsaVar, byte b) {
        this.a = b;
        this.b = qsaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qsa qsaVar = this.b;
        switch (b) {
            case 0:
                qsaVar.O0 = null;
                break;
            default:
                t7 t7Var = qsaVar.q0;
                qsaVar.i1 = null;
                boolean z = qsaVar.l1;
                kra[] kraVarArr = qsaVar.n0;
                if (z) {
                    kraVarArr[1].setVisibility(8);
                    if (t7Var == null || qsaVar.s()) {
                        qsaVar.r0 = qsaVar.X(0.0f);
                        qsaVar.P1(0.0f);
                    } else {
                        qsaVar.setSearchItemVisibility(qsaVar.w0() ? 8 : 4);
                        qsaVar.r0 = 0.0f;
                    }
                    qsaVar.L1(false);
                    qsaVar.A0 = (byte) 0;
                } else {
                    kra kraVar = kraVarArr[0];
                    kraVarArr[0] = kraVarArr[1];
                    kraVarArr[1] = kraVar;
                    kraVar.setVisibility(8);
                    if (t7Var != null && qsaVar.A0 == 2) {
                        qsaVar.setSearchItemVisibility(qsaVar.w0() ? 8 : 4);
                    }
                    qsaVar.A0 = (byte) 0;
                    qsaVar.k1(1.0f, kraVarArr[0].F);
                    qsaVar.W0();
                    qsaVar.u1();
                }
                qsaVar.j1 = false;
                qsaVar.B1 = false;
                qsaVar.A1 = false;
                qsaVar.setHeaderEnabled(true);
                qsaVar.L0.setEnabled(true);
                break;
        }
    }
}
