// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qpa extends kra {
    public final /* synthetic */ qsa Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qpa(qsa qsaVar, Context context) {
        super(context);
        this.Q = qsaVar;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        kra kraVar;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        qsa qsaVar = this.Q;
        kra[] kraVarArr = qsaVar.n0;
        if (kraVarArr[0] == this) {
            float f2 = translationX - f;
            l45 l45Var = qsaVar.m2;
            if (l45Var != null) {
                float f3 = qsaVar.n2 + f2;
                qsaVar.n2 = f3;
                int i = (int) f3;
                if (i != 0) {
                    qsaVar.n2 = f3 - i;
                    l45Var.h(i, 0);
                }
            }
        }
        if (qsaVar.j1 && (kraVar = kraVarArr[0]) == this) {
            float abs = Math.abs(kraVar.getTranslationX()) / kraVarArr[0].getMeasuredWidth();
            qsaVar.k1(abs, kraVarArr[1].F);
            if (qsaVar.s()) {
                byte b = qsaVar.A0;
                if (b == 2) {
                    qsaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    qsaVar.r0 = abs;
                }
                qsaVar.P1(abs);
                float W = qsaVar.W(abs);
                qsaVar.s0 = W;
                qsaVar.u0.setVisibility((W == 0.0f || !qsaVar.s() || qsaVar.n0()) ? 4 : 0);
            } else {
                qsaVar.r0 = 0.0f;
            }
            qsaVar.L1(false);
        }
        qsaVar.D();
        rm3 rm3Var = qsaVar.S0;
        if (rm3Var != null) {
            rm3Var.setTranslationY(qsaVar.Q1);
        }
    }
}
