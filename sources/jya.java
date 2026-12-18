// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jya extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m0b b;

    public /* synthetic */ jya(m0b m0bVar, byte b) {
        this.a = b;
        this.b = m0bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        m0b m0bVar = this.b;
        switch (b) {
            case 0:
                m0bVar.C0 = null;
                break;
            default:
                t7 t7Var = m0bVar.e0;
                m0bVar.W0 = null;
                boolean z = m0bVar.Z0;
                hza[] hzaVarArr = m0bVar.b0;
                if (z) {
                    hzaVarArr[1].setVisibility(8);
                    if (t7Var == null || m0bVar.q()) {
                        m0bVar.f0 = m0bVar.V(0.0f);
                        m0bVar.O1(0.0f);
                    } else {
                        m0bVar.setSearchItemVisibility(m0bVar.x0() ? 8 : 4);
                        m0bVar.f0 = 0.0f;
                    }
                    m0bVar.K1(false);
                    m0bVar.o0 = (byte) 0;
                } else {
                    hza hzaVar = hzaVarArr[0];
                    hzaVarArr[0] = hzaVarArr[1];
                    hzaVarArr[1] = hzaVar;
                    hzaVar.setVisibility(8);
                    if (t7Var != null && m0bVar.o0 == 2) {
                        m0bVar.setSearchItemVisibility(m0bVar.x0() ? 8 : 4);
                    }
                    m0bVar.o0 = (byte) 0;
                    m0bVar.l1(1.0f, hzaVarArr[0].y);
                    m0bVar.X0();
                    m0bVar.u1();
                }
                m0bVar.X0 = false;
                m0bVar.l1 = false;
                m0bVar.k1 = false;
                m0bVar.setHeaderEnabled(true);
                m0bVar.z0.setEnabled(true);
                break;
        }
    }
}
