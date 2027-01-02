// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ffa extends ega {
    public final /* synthetic */ yga U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ffa(yga ygaVar, Context context) {
        super(context);
        this.U = ygaVar;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        ega egaVar;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        yga ygaVar = this.U;
        ega[] egaVarArr = ygaVar.b0;
        if (egaVarArr[0] == this) {
            float f2 = translationX - f;
            n15 n15Var = ygaVar.W1;
            if (n15Var != null) {
                float f3 = ygaVar.X1 + f2;
                ygaVar.X1 = f3;
                int i = (int) f3;
                if (i != 0) {
                    ygaVar.X1 = f3 - i;
                    n15Var.h(i, 0);
                }
            }
        }
        if (ygaVar.Z0 && (egaVar = egaVarArr[0]) == this) {
            float abs = Math.abs(egaVar.getTranslationX()) / egaVarArr[0].getMeasuredWidth();
            ygaVar.n1(abs, egaVarArr[1].y);
            if (ygaVar.q()) {
                byte b = ygaVar.o0;
                if (b == 2) {
                    ygaVar.f0 = 1.0f - abs;
                } else if (b == 1) {
                    ygaVar.f0 = abs;
                }
                ygaVar.Q1(abs);
                float W = ygaVar.W(abs);
                ygaVar.g0 = W;
                ygaVar.i0.setVisibility((W == 0.0f || !ygaVar.q() || ygaVar.o0()) ? 4 : 0);
            } else {
                ygaVar.f0 = 0.0f;
            }
            ygaVar.M1(false);
        }
        ygaVar.C();
        gk3 gk3Var = ygaVar.G0;
        if (gk3Var != null) {
            gk3Var.setTranslationY(ygaVar.B1);
        }
    }
}
