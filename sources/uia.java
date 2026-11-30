// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class uia extends nka {
    public final /* synthetic */ sla Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uia(sla slaVar, Context context) {
        super(context);
        this.Q = slaVar;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        nka nkaVar;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        sla slaVar = this.Q;
        nka[] nkaVarArr = slaVar.n0;
        if (nkaVarArr[0] == this) {
            float f2 = translationX - f;
            sz4 sz4Var = slaVar.h2;
            if (sz4Var != null) {
                float f3 = slaVar.i2 + f2;
                slaVar.i2 = f3;
                int i = (int) f3;
                if (i != 0) {
                    slaVar.i2 = f3 - i;
                    sz4Var.h(i, 0);
                }
            }
        }
        if (slaVar.j1 && (nkaVar = nkaVarArr[0]) == this) {
            float abs = Math.abs(nkaVar.getTranslationX()) / nkaVarArr[0].getMeasuredWidth();
            slaVar.g1(abs, nkaVarArr[1].F);
            if (slaVar.q()) {
                byte b = slaVar.A0;
                if (b == 2) {
                    slaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    slaVar.r0 = abs;
                }
                slaVar.K1(abs);
                float U = slaVar.U(abs);
                slaVar.s0 = U;
                slaVar.u0.setVisibility((U == 0.0f || !slaVar.q() || slaVar.k0()) ? 4 : 0);
            } else {
                slaVar.r0 = 0.0f;
            }
            slaVar.G1(false);
        }
        slaVar.C();
        gk3 gk3Var = slaVar.S0;
        if (gk3Var != null) {
            gk3Var.setTranslationY(slaVar.O1);
        }
    }
}
