// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class gla extends zma {
    public final /* synthetic */ foa Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gla(foa foaVar, Context context) {
        super(context);
        this.Q = foaVar;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        zma zmaVar;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        foa foaVar = this.Q;
        zma[] zmaVarArr = foaVar.n0;
        if (zmaVarArr[0] == this) {
            float f2 = translationX - f;
            j15 j15Var = foaVar.h2;
            if (j15Var != null) {
                float f3 = foaVar.i2 + f2;
                foaVar.i2 = f3;
                int i = (int) f3;
                if (i != 0) {
                    foaVar.i2 = f3 - i;
                    j15Var.h(i, 0);
                }
            }
        }
        if (foaVar.j1 && (zmaVar = zmaVarArr[0]) == this) {
            float abs = Math.abs(zmaVar.getTranslationX()) / zmaVarArr[0].getMeasuredWidth();
            foaVar.g1(abs, zmaVarArr[1].F);
            if (foaVar.q()) {
                byte b = foaVar.A0;
                if (b == 2) {
                    foaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    foaVar.r0 = abs;
                }
                foaVar.K1(abs);
                float U = foaVar.U(abs);
                foaVar.s0 = U;
                foaVar.u0.setVisibility((U == 0.0f || !foaVar.q() || foaVar.k0()) ? 4 : 0);
            } else {
                foaVar.r0 = 0.0f;
            }
            foaVar.G1(false);
        }
        foaVar.C();
        bl3 bl3Var = foaVar.S0;
        if (bl3Var != null) {
            bl3Var.setTranslationY(foaVar.O1);
        }
    }
}
