// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hza extends w0b {
    public final /* synthetic */ a2b U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hza(a2b a2bVar, Context context) {
        super(context);
        this.U = a2bVar;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        w0b w0bVar;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        a2b a2bVar = this.U;
        w0b[] w0bVarArr = a2bVar.b0;
        if (w0bVarArr[0] == this) {
            float f2 = translationX - f;
            ka5 ka5Var = a2bVar.W1;
            if (ka5Var != null) {
                float f3 = a2bVar.X1 + f2;
                a2bVar.X1 = f3;
                int i = (int) f3;
                if (i != 0) {
                    a2bVar.X1 = f3 - i;
                    ka5Var.h(i, 0);
                }
            }
        }
        if (a2bVar.Z0 && (w0bVar = w0bVarArr[0]) == this) {
            float abs = Math.abs(w0bVar.getTranslationX()) / w0bVarArr[0].getMeasuredWidth();
            a2bVar.m1(abs, w0bVarArr[1].y);
            if (a2bVar.q()) {
                byte b = a2bVar.o0;
                if (b == 2) {
                    a2bVar.f0 = 1.0f - abs;
                } else if (b == 1) {
                    a2bVar.f0 = abs;
                }
                a2bVar.P1(abs);
                float V = a2bVar.V(abs);
                a2bVar.g0 = V;
                a2bVar.i0.setVisibility((V == 0.0f || !a2bVar.q() || a2bVar.n0()) ? 4 : 0);
            } else {
                a2bVar.f0 = 0.0f;
            }
            a2bVar.L1(false);
        }
        a2bVar.C();
        jq3 jq3Var = a2bVar.G0;
        if (jq3Var != null) {
            jq3Var.setTranslationY(a2bVar.B1);
        }
    }
}
