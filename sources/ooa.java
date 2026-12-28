// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ooa extends spa {
    public final /* synthetic */ uqa U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ooa(uqa uqaVar, Context context) {
        super(context);
        this.U = uqaVar;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        spa spaVar;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        uqa uqaVar = this.U;
        spa[] spaVarArr = uqaVar.b0;
        if (spaVarArr[0] == this) {
            float f2 = translationX - f;
            c65 c65Var = uqaVar.W1;
            if (c65Var != null) {
                float f3 = uqaVar.X1 + f2;
                uqaVar.X1 = f3;
                int i = (int) f3;
                if (i != 0) {
                    uqaVar.X1 = f3 - i;
                    c65Var.h(i, 0);
                }
            }
        }
        if (uqaVar.Z0 && (spaVar = spaVarArr[0]) == this) {
            float abs = Math.abs(spaVar.getTranslationX()) / spaVarArr[0].getMeasuredWidth();
            uqaVar.n1(abs, spaVarArr[1].y);
            if (uqaVar.q()) {
                byte b = uqaVar.o0;
                if (b == 2) {
                    uqaVar.f0 = 1.0f - abs;
                } else if (b == 1) {
                    uqaVar.f0 = abs;
                }
                uqaVar.Q1(abs);
                float W = uqaVar.W(abs);
                uqaVar.g0 = W;
                uqaVar.i0.setVisibility((W == 0.0f || !uqaVar.q() || uqaVar.o0()) ? 4 : 0);
            } else {
                uqaVar.f0 = 0.0f;
            }
            uqaVar.M1(false);
        }
        uqaVar.C();
        cn3 cn3Var = uqaVar.G0;
        if (cn3Var != null) {
            cn3Var.setTranslationY(uqaVar.B1);
        }
    }
}
