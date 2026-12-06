// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ooa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oqa b;

    public /* synthetic */ ooa(oqa oqaVar, byte b) {
        this.a = b;
        this.b = oqaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        oqa oqaVar = this.b;
        switch (b) {
            case 0:
                oqaVar.O0 = null;
                break;
            default:
                t7 t7Var = oqaVar.q0;
                oqaVar.i1 = null;
                boolean z = oqaVar.l1;
                jpa[] jpaVarArr = oqaVar.n0;
                if (z) {
                    jpaVarArr[1].setVisibility(8);
                    if (t7Var == null || oqaVar.r()) {
                        oqaVar.r0 = oqaVar.X(0.0f);
                        oqaVar.P1(0.0f);
                    } else {
                        oqaVar.setSearchItemVisibility(oqaVar.w0() ? 8 : 4);
                        oqaVar.r0 = 0.0f;
                    }
                    oqaVar.L1(false);
                    oqaVar.A0 = (byte) 0;
                } else {
                    jpa jpaVar = jpaVarArr[0];
                    jpaVarArr[0] = jpaVarArr[1];
                    jpaVarArr[1] = jpaVar;
                    jpaVar.setVisibility(8);
                    if (t7Var != null && oqaVar.A0 == 2) {
                        oqaVar.setSearchItemVisibility(oqaVar.w0() ? 8 : 4);
                    }
                    oqaVar.A0 = (byte) 0;
                    oqaVar.k1(1.0f, jpaVarArr[0].F);
                    oqaVar.W0();
                    oqaVar.u1();
                }
                oqaVar.j1 = false;
                oqaVar.B1 = false;
                oqaVar.A1 = false;
                oqaVar.setHeaderEnabled(true);
                oqaVar.L0.setEnabled(true);
                break;
        }
    }
}
