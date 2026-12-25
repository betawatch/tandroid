// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class hya extends wza {
    public final /* synthetic */ a1b U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hya(a1b a1bVar, Context context) {
        super(context);
        this.U = a1bVar;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        wza wzaVar;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        a1b a1bVar = this.U;
        wza[] wzaVarArr = a1bVar.b0;
        if (wzaVarArr[0] == this) {
            float f2 = translationX - f;
            ia5 ia5Var = a1bVar.W1;
            if (ia5Var != null) {
                float f3 = a1bVar.X1 + f2;
                a1bVar.X1 = f3;
                int i = (int) f3;
                if (i != 0) {
                    a1bVar.X1 = f3 - i;
                    ia5Var.h(i, 0);
                }
            }
        }
        if (a1bVar.Z0 && (wzaVar = wzaVarArr[0]) == this) {
            float abs = Math.abs(wzaVar.getTranslationX()) / wzaVarArr[0].getMeasuredWidth();
            a1bVar.m1(abs, wzaVarArr[1].y);
            if (a1bVar.q()) {
                byte b = a1bVar.o0;
                if (b == 2) {
                    a1bVar.f0 = 1.0f - abs;
                } else if (b == 1) {
                    a1bVar.f0 = abs;
                }
                a1bVar.P1(abs);
                float V = a1bVar.V(abs);
                a1bVar.g0 = V;
                a1bVar.i0.setVisibility((V == 0.0f || !a1bVar.q() || a1bVar.n0()) ? 4 : 0);
            } else {
                a1bVar.f0 = 0.0f;
            }
            a1bVar.L1(false);
        }
        a1bVar.C();
        hq3 hq3Var = a1bVar.G0;
        if (hq3Var != null) {
            hq3Var.setTranslationY(a1bVar.B1);
        }
    }
}
