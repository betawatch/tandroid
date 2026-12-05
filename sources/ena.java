// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ena extends xoa {
    public final /* synthetic */ bqa Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ena(bqa bqaVar, Context context) {
        super(context);
        this.Q = bqaVar;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        xoa xoaVar;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        bqa bqaVar = this.Q;
        xoa[] xoaVarArr = bqaVar.n0;
        if (xoaVarArr[0] == this) {
            float f2 = translationX - f;
            n25 n25Var = bqaVar.j2;
            if (n25Var != null) {
                float f3 = bqaVar.k2 + f2;
                bqaVar.k2 = f3;
                int i = (int) f3;
                if (i != 0) {
                    bqaVar.k2 = f3 - i;
                    n25Var.h(i, 0);
                }
            }
        }
        if (bqaVar.j1 && (xoaVar = xoaVarArr[0]) == this) {
            float abs = Math.abs(xoaVar.getTranslationX()) / xoaVarArr[0].getMeasuredWidth();
            bqaVar.k1(abs, xoaVarArr[1].F);
            if (bqaVar.s()) {
                byte b = bqaVar.A0;
                if (b == 2) {
                    bqaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    bqaVar.r0 = abs;
                }
                bqaVar.P1(abs);
                float W = bqaVar.W(abs);
                bqaVar.s0 = W;
                bqaVar.u0.setVisibility((W == 0.0f || !bqaVar.s() || bqaVar.n0()) ? 4 : 0);
            } else {
                bqaVar.r0 = 0.0f;
            }
            bqaVar.L1(false);
        }
        bqaVar.D();
        ul3 ul3Var = bqaVar.S0;
        if (ul3Var != null) {
            ul3Var.setTranslationY(bqaVar.Q1);
        }
    }
}
