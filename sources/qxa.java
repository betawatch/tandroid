// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qxa extends hza {
    public final /* synthetic */ m0b U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qxa(m0b m0bVar, Context context) {
        super(context);
        this.U = m0bVar;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        hza hzaVar;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        m0b m0bVar = this.U;
        hza[] hzaVarArr = m0bVar.b0;
        if (hzaVarArr[0] == this) {
            float f2 = translationX - f;
            b95 b95Var = m0bVar.V1;
            if (b95Var != null) {
                float f3 = m0bVar.W1 + f2;
                m0bVar.W1 = f3;
                int i = (int) f3;
                if (i != 0) {
                    m0bVar.W1 = f3 - i;
                    b95Var.h(i, 0);
                }
            }
        }
        if (m0bVar.X0 && (hzaVar = hzaVarArr[0]) == this) {
            float abs = Math.abs(hzaVar.getTranslationX()) / hzaVarArr[0].getMeasuredWidth();
            m0bVar.l1(abs, hzaVarArr[1].y);
            if (m0bVar.q()) {
                byte b = m0bVar.o0;
                if (b == 2) {
                    m0bVar.f0 = 1.0f - abs;
                } else if (b == 1) {
                    m0bVar.f0 = abs;
                }
                m0bVar.O1(abs);
                float U = m0bVar.U(abs);
                m0bVar.g0 = U;
                m0bVar.i0.setVisibility((U == 0.0f || !m0bVar.q() || m0bVar.m0()) ? 4 : 0);
            } else {
                m0bVar.f0 = 0.0f;
            }
            m0bVar.K1(false);
        }
        m0bVar.C();
        ep3 ep3Var = m0bVar.G0;
        if (ep3Var != null) {
            ep3Var.setTranslationY(m0bVar.z1);
        }
    }
}
