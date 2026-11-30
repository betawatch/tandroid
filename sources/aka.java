// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class aka extends tla {
    public final /* synthetic */ yma Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aka(yma ymaVar, Context context) {
        super(context);
        this.Q = ymaVar;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        tla tlaVar;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        yma ymaVar = this.Q;
        tla[] tlaVarArr = ymaVar.n0;
        if (tlaVarArr[0] == this) {
            float f2 = translationX - f;
            n05 n05Var = ymaVar.h2;
            if (n05Var != null) {
                float f3 = ymaVar.i2 + f2;
                ymaVar.i2 = f3;
                int i = (int) f3;
                if (i != 0) {
                    ymaVar.i2 = f3 - i;
                    n05Var.h(i, 0);
                }
            }
        }
        if (ymaVar.j1 && (tlaVar = tlaVarArr[0]) == this) {
            float abs = Math.abs(tlaVar.getTranslationX()) / tlaVarArr[0].getMeasuredWidth();
            ymaVar.g1(abs, tlaVarArr[1].F);
            if (ymaVar.q()) {
                byte b = ymaVar.A0;
                if (b == 2) {
                    ymaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    ymaVar.r0 = abs;
                }
                ymaVar.K1(abs);
                float U = ymaVar.U(abs);
                ymaVar.s0 = U;
                ymaVar.u0.setVisibility((U == 0.0f || !ymaVar.q() || ymaVar.k0()) ? 4 : 0);
            } else {
                ymaVar.r0 = 0.0f;
            }
            ymaVar.G1(false);
        }
        ymaVar.C();
        jk3 jk3Var = ymaVar.S0;
        if (jk3Var != null) {
            jk3Var.setTranslationY(ymaVar.O1);
        }
    }
}
