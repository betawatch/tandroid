// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qna extends jpa {
    public final /* synthetic */ oqa Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qna(oqa oqaVar, Context context) {
        super(context);
        this.Q = oqaVar;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        jpa jpaVar;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        oqa oqaVar = this.Q;
        jpa[] jpaVarArr = oqaVar.n0;
        if (jpaVarArr[0] == this) {
            float f2 = translationX - f;
            t25 t25Var = oqaVar.m2;
            if (t25Var != null) {
                float f3 = oqaVar.n2 + f2;
                oqaVar.n2 = f3;
                int i = (int) f3;
                if (i != 0) {
                    oqaVar.n2 = f3 - i;
                    t25Var.h(i, 0);
                }
            }
        }
        if (oqaVar.j1 && (jpaVar = jpaVarArr[0]) == this) {
            float abs = Math.abs(jpaVar.getTranslationX()) / jpaVarArr[0].getMeasuredWidth();
            oqaVar.k1(abs, jpaVarArr[1].F);
            if (oqaVar.r()) {
                byte b = oqaVar.A0;
                if (b == 2) {
                    oqaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    oqaVar.r0 = abs;
                }
                oqaVar.P1(abs);
                float W = oqaVar.W(abs);
                oqaVar.s0 = W;
                oqaVar.u0.setVisibility((W == 0.0f || !oqaVar.r() || oqaVar.n0()) ? 4 : 0);
            } else {
                oqaVar.r0 = 0.0f;
            }
            oqaVar.L1(false);
        }
        oqaVar.D();
        am3 am3Var = oqaVar.S0;
        if (am3Var != null) {
            am3Var.setTranslationY(oqaVar.Q1);
        }
    }
}
