// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hqa extends lra {
    public final /* synthetic */ nsa U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hqa(nsa nsaVar, Context context) {
        super(context);
        this.U = nsaVar;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        lra lraVar;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        nsa nsaVar = this.U;
        lra[] lraVarArr = nsaVar.b0;
        if (lraVarArr[0] == this) {
            float f2 = translationX - f;
            d65 d65Var = nsaVar.W1;
            if (d65Var != null) {
                float f3 = nsaVar.X1 + f2;
                nsaVar.X1 = f3;
                int i = (int) f3;
                if (i != 0) {
                    nsaVar.X1 = f3 - i;
                    d65Var.h(i, 0);
                }
            }
        }
        if (nsaVar.Z0 && (lraVar = lraVarArr[0]) == this) {
            float abs = Math.abs(lraVar.getTranslationX()) / lraVarArr[0].getMeasuredWidth();
            nsaVar.n1(abs, lraVarArr[1].y);
            if (nsaVar.q()) {
                byte b = nsaVar.o0;
                if (b == 2) {
                    nsaVar.f0 = 1.0f - abs;
                } else if (b == 1) {
                    nsaVar.f0 = abs;
                }
                nsaVar.Q1(abs);
                float W = nsaVar.W(abs);
                nsaVar.g0 = W;
                nsaVar.i0.setVisibility((W == 0.0f || !nsaVar.q() || nsaVar.o0()) ? 4 : 0);
            } else {
                nsaVar.f0 = 0.0f;
            }
            nsaVar.M1(false);
        }
        nsaVar.C();
        dn3 dn3Var = nsaVar.G0;
        if (dn3Var != null) {
            dn3Var.setTranslationY(nsaVar.B1);
        }
    }
}
