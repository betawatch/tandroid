// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bja extends uka {
    public final /* synthetic */ zla Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bja(zla zlaVar, Context context) {
        super(context);
        this.Q = zlaVar;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        uka ukaVar;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        zla zlaVar = this.Q;
        uka[] ukaVarArr = zlaVar.n0;
        if (ukaVarArr[0] == this) {
            float f2 = translationX - f;
            o05 o05Var = zlaVar.h2;
            if (o05Var != null) {
                float f3 = zlaVar.i2 + f2;
                zlaVar.i2 = f3;
                int i = (int) f3;
                if (i != 0) {
                    zlaVar.i2 = f3 - i;
                    o05Var.h(i, 0);
                }
            }
        }
        if (zlaVar.j1 && (ukaVar = ukaVarArr[0]) == this) {
            float abs = Math.abs(ukaVar.getTranslationX()) / ukaVarArr[0].getMeasuredWidth();
            zlaVar.g1(abs, ukaVarArr[1].F);
            if (zlaVar.q()) {
                byte b = zlaVar.A0;
                if (b == 2) {
                    zlaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    zlaVar.r0 = abs;
                }
                zlaVar.K1(abs);
                float U = zlaVar.U(abs);
                zlaVar.s0 = U;
                zlaVar.u0.setVisibility((U == 0.0f || !zlaVar.q() || zlaVar.k0()) ? 4 : 0);
            } else {
                zlaVar.r0 = 0.0f;
            }
            zlaVar.G1(false);
        }
        zlaVar.C();
        el3 el3Var = zlaVar.S0;
        if (el3Var != null) {
            el3Var.setTranslationY(zlaVar.O1);
        }
    }
}
