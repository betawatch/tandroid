// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class npa extends gra {
    public final /* synthetic */ nsa Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public npa(nsa nsaVar, Context context) {
        super(context);
        this.Q = nsaVar;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        gra graVar;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        nsa nsaVar = this.Q;
        gra[] graVarArr = nsaVar.n0;
        if (graVarArr[0] == this) {
            float f2 = translationX - f;
            j45 j45Var = nsaVar.m2;
            if (j45Var != null) {
                float f3 = nsaVar.n2 + f2;
                nsaVar.n2 = f3;
                int i = (int) f3;
                if (i != 0) {
                    nsaVar.n2 = f3 - i;
                    j45Var.h(i, 0);
                }
            }
        }
        if (nsaVar.j1 && (graVar = graVarArr[0]) == this) {
            float abs = Math.abs(graVar.getTranslationX()) / graVarArr[0].getMeasuredWidth();
            nsaVar.k1(abs, graVarArr[1].F);
            if (nsaVar.s()) {
                byte b = nsaVar.A0;
                if (b == 2) {
                    nsaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    nsaVar.r0 = abs;
                }
                nsaVar.P1(abs);
                float W = nsaVar.W(abs);
                nsaVar.s0 = W;
                nsaVar.u0.setVisibility((W == 0.0f || !nsaVar.s() || nsaVar.n0()) ? 4 : 0);
            } else {
                nsaVar.r0 = 0.0f;
            }
            nsaVar.L1(false);
        }
        nsaVar.D();
        qm3 qm3Var = nsaVar.S0;
        if (qm3Var != null) {
            qm3Var.setTranslationY(nsaVar.Q1);
        }
    }
}
