// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class qra extends gta {
    public final /* synthetic */ kua R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qra(kua kuaVar, Context context) {
        super(context);
        this.R = kuaVar;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        gta gtaVar;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        kua kuaVar = this.R;
        gta[] gtaVarArr = kuaVar.V;
        if (gtaVarArr[0] == this) {
            float f2 = translationX - f;
            x45 x45Var = kuaVar.T1;
            if (x45Var != null) {
                float f3 = kuaVar.U1 + f2;
                kuaVar.U1 = f3;
                int i = (int) f3;
                if (i != 0) {
                    kuaVar.U1 = f3 - i;
                    x45Var.h(i, 0);
                }
            }
        }
        if (kuaVar.W0 && (gtaVar = gtaVarArr[0]) == this) {
            float abs = Math.abs(gtaVar.getTranslationX()) / gtaVarArr[0].getMeasuredWidth();
            kuaVar.m1(abs, gtaVarArr[1].y);
            if (kuaVar.q()) {
                byte b = kuaVar.l0;
                if (b == 2) {
                    kuaVar.c0 = 1.0f - abs;
                } else if (b == 1) {
                    kuaVar.c0 = abs;
                }
                kuaVar.P1(abs);
                float V = kuaVar.V(abs);
                kuaVar.d0 = V;
                kuaVar.f0.setVisibility((V == 0.0f || !kuaVar.q() || kuaVar.n0()) ? 4 : 0);
            } else {
                kuaVar.c0 = 0.0f;
            }
            kuaVar.L1(false);
        }
        kuaVar.C();
        rm3 rm3Var = kuaVar.D0;
        if (rm3Var != null) {
            rm3Var.setTranslationY(kuaVar.y1);
        }
    }
}
