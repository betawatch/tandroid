// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class rpa extends lra {
    public final /* synthetic */ rsa Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rpa(rsa rsaVar, Context context) {
        super(context);
        this.Q = rsaVar;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        lra lraVar;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        rsa rsaVar = this.Q;
        lra[] lraVarArr = rsaVar.n0;
        if (lraVarArr[0] == this) {
            float f2 = translationX - f;
            m45 m45Var = rsaVar.m2;
            if (m45Var != null) {
                float f3 = rsaVar.n2 + f2;
                rsaVar.n2 = f3;
                int i = (int) f3;
                if (i != 0) {
                    rsaVar.n2 = f3 - i;
                    m45Var.h(i, 0);
                }
            }
        }
        if (rsaVar.j1 && (lraVar = lraVarArr[0]) == this) {
            float abs = Math.abs(lraVar.getTranslationX()) / lraVarArr[0].getMeasuredWidth();
            rsaVar.k1(abs, lraVarArr[1].F);
            if (rsaVar.s()) {
                byte b = rsaVar.A0;
                if (b == 2) {
                    rsaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    rsaVar.r0 = abs;
                }
                rsaVar.P1(abs);
                float W = rsaVar.W(abs);
                rsaVar.s0 = W;
                rsaVar.u0.setVisibility((W == 0.0f || !rsaVar.s() || rsaVar.n0()) ? 4 : 0);
            } else {
                rsaVar.r0 = 0.0f;
            }
            rsaVar.L1(false);
        }
        rsaVar.D();
        rm3 rm3Var = rsaVar.S0;
        if (rm3Var != null) {
            rm3Var.setTranslationY(rsaVar.Q1);
        }
    }
}
