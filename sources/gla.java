// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class gla extends zma {
    public final /* synthetic */ eoa Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gla(eoa eoaVar, Context context) {
        super(context);
        this.Q = eoaVar;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        zma zmaVar;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        eoa eoaVar = this.Q;
        zma[] zmaVarArr = eoaVar.n0;
        if (zmaVarArr[0] == this) {
            float f2 = translationX - f;
            k15 k15Var = eoaVar.h2;
            if (k15Var != null) {
                float f3 = eoaVar.i2 + f2;
                eoaVar.i2 = f3;
                int i = (int) f3;
                if (i != 0) {
                    eoaVar.i2 = f3 - i;
                    k15Var.h(i, 0);
                }
            }
        }
        if (eoaVar.j1 && (zmaVar = zmaVarArr[0]) == this) {
            float abs = Math.abs(zmaVar.getTranslationX()) / zmaVarArr[0].getMeasuredWidth();
            eoaVar.g1(abs, zmaVarArr[1].F);
            if (eoaVar.q()) {
                byte b = eoaVar.A0;
                if (b == 2) {
                    eoaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    eoaVar.r0 = abs;
                }
                eoaVar.K1(abs);
                float U = eoaVar.U(abs);
                eoaVar.s0 = U;
                eoaVar.u0.setVisibility((U == 0.0f || !eoaVar.q() || eoaVar.k0()) ? 4 : 0);
            } else {
                eoaVar.r0 = 0.0f;
            }
            eoaVar.G1(false);
        }
        eoaVar.C();
        bl3 bl3Var = eoaVar.S0;
        if (bl3Var != null) {
            bl3Var.setTranslationY(eoaVar.O1);
        }
    }
}
