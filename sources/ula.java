// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ula extends nna {
    public final /* synthetic */ toa Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ula(toa toaVar, Context context) {
        super(context);
        this.Q = toaVar;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        nna nnaVar;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        toa toaVar = this.Q;
        nna[] nnaVarArr = toaVar.n0;
        if (nnaVarArr[0] == this) {
            float f2 = translationX - f;
            d25 d25Var = toaVar.h2;
            if (d25Var != null) {
                float f3 = toaVar.i2 + f2;
                toaVar.i2 = f3;
                int i = (int) f3;
                if (i != 0) {
                    toaVar.i2 = f3 - i;
                    d25Var.h(i, 0);
                }
            }
        }
        if (toaVar.j1 && (nnaVar = nnaVarArr[0]) == this) {
            float abs = Math.abs(nnaVar.getTranslationX()) / nnaVarArr[0].getMeasuredWidth();
            toaVar.g1(abs, nnaVarArr[1].F);
            if (toaVar.q()) {
                byte b = toaVar.A0;
                if (b == 2) {
                    toaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    toaVar.r0 = abs;
                }
                toaVar.K1(abs);
                float U = toaVar.U(abs);
                toaVar.s0 = U;
                toaVar.u0.setVisibility((U == 0.0f || !toaVar.q() || toaVar.k0()) ? 4 : 0);
            } else {
                toaVar.r0 = 0.0f;
            }
            toaVar.G1(false);
        }
        toaVar.C();
        ul3 ul3Var = toaVar.S0;
        if (ul3Var != null) {
            ul3Var.setTranslationY(toaVar.O1);
        }
    }
}
