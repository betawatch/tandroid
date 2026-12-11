// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class eoa extends ypa {
    public final /* synthetic */ era Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eoa(era eraVar, Context context) {
        super(context);
        this.Q = eraVar;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        ypa ypaVar;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        era eraVar = this.Q;
        ypa[] ypaVarArr = eraVar.n0;
        if (ypaVarArr[0] == this) {
            float f2 = translationX - f;
            y35 y35Var = eraVar.m2;
            if (y35Var != null) {
                float f3 = eraVar.n2 + f2;
                eraVar.n2 = f3;
                int i = (int) f3;
                if (i != 0) {
                    eraVar.n2 = f3 - i;
                    y35Var.h(i, 0);
                }
            }
        }
        if (eraVar.j1 && (ypaVar = ypaVarArr[0]) == this) {
            float abs = Math.abs(ypaVar.getTranslationX()) / ypaVarArr[0].getMeasuredWidth();
            eraVar.k1(abs, ypaVarArr[1].F);
            if (eraVar.r()) {
                byte b = eraVar.A0;
                if (b == 2) {
                    eraVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    eraVar.r0 = abs;
                }
                eraVar.P1(abs);
                float W = eraVar.W(abs);
                eraVar.s0 = W;
                eraVar.u0.setVisibility((W == 0.0f || !eraVar.r() || eraVar.n0()) ? 4 : 0);
            } else {
                eraVar.r0 = 0.0f;
            }
            eraVar.L1(false);
        }
        eraVar.D();
        dm3 dm3Var = eraVar.S0;
        if (dm3Var != null) {
            dm3Var.setTranslationY(eraVar.Q1);
        }
    }
}
