// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class loa extends eqa {
    public final /* synthetic */ kra Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public loa(kra kraVar, Context context) {
        super(context);
        this.Q = kraVar;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        eqa eqaVar;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        kra kraVar = this.Q;
        eqa[] eqaVarArr = kraVar.n0;
        if (eqaVarArr[0] == this) {
            float f2 = translationX - f;
            y35 y35Var = kraVar.m2;
            if (y35Var != null) {
                float f3 = kraVar.n2 + f2;
                kraVar.n2 = f3;
                int i = (int) f3;
                if (i != 0) {
                    kraVar.n2 = f3 - i;
                    y35Var.h(i, 0);
                }
            }
        }
        if (kraVar.j1 && (eqaVar = eqaVarArr[0]) == this) {
            float abs = Math.abs(eqaVar.getTranslationX()) / eqaVarArr[0].getMeasuredWidth();
            kraVar.k1(abs, eqaVarArr[1].F);
            if (kraVar.s()) {
                byte b = kraVar.A0;
                if (b == 2) {
                    kraVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    kraVar.r0 = abs;
                }
                kraVar.P1(abs);
                float W = kraVar.W(abs);
                kraVar.s0 = W;
                kraVar.u0.setVisibility((W == 0.0f || !kraVar.s() || kraVar.n0()) ? 4 : 0);
            } else {
                kraVar.r0 = 0.0f;
            }
            kraVar.L1(false);
        }
        kraVar.D();
        em3 em3Var = kraVar.S0;
        if (em3Var != null) {
            em3Var.setTranslationY(kraVar.Q1);
        }
    }
}
