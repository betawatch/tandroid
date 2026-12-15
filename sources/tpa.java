// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class tpa extends nra {
    public final /* synthetic */ tsa Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tpa(tsa tsaVar, Context context) {
        super(context);
        this.Q = tsaVar;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        nra nraVar;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        tsa tsaVar = this.Q;
        nra[] nraVarArr = tsaVar.n0;
        if (nraVarArr[0] == this) {
            float f2 = translationX - f;
            o45 o45Var = tsaVar.m2;
            if (o45Var != null) {
                float f3 = tsaVar.n2 + f2;
                tsaVar.n2 = f3;
                int i = (int) f3;
                if (i != 0) {
                    tsaVar.n2 = f3 - i;
                    o45Var.h(i, 0);
                }
            }
        }
        if (tsaVar.j1 && (nraVar = nraVarArr[0]) == this) {
            float abs = Math.abs(nraVar.getTranslationX()) / nraVarArr[0].getMeasuredWidth();
            tsaVar.k1(abs, nraVarArr[1].F);
            if (tsaVar.s()) {
                byte b = tsaVar.A0;
                if (b == 2) {
                    tsaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    tsaVar.r0 = abs;
                }
                tsaVar.P1(abs);
                float W = tsaVar.W(abs);
                tsaVar.s0 = W;
                tsaVar.u0.setVisibility((W == 0.0f || !tsaVar.s() || tsaVar.n0()) ? 4 : 0);
            } else {
                tsaVar.r0 = 0.0f;
            }
            tsaVar.L1(false);
        }
        tsaVar.D();
        rm3 rm3Var = tsaVar.S0;
        if (rm3Var != null) {
            rm3Var.setTranslationY(tsaVar.Q1);
        }
    }
}
