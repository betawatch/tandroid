// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sya extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t0b b;

    public /* synthetic */ sya(t0b t0bVar, byte b) {
        this.a = b;
        this.b = t0bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        t0b t0bVar = this.b;
        switch (b) {
            case 0:
                t0bVar.C0 = null;
                break;
            default:
                t7 t7Var = t0bVar.e0;
                t0bVar.Y0 = null;
                boolean z = t0bVar.b1;
                pza[] pzaVarArr = t0bVar.b0;
                if (z) {
                    pzaVarArr[1].setVisibility(8);
                    if (t7Var == null || t0bVar.q()) {
                        t0bVar.f0 = t0bVar.W(0.0f);
                        t0bVar.P1(0.0f);
                    } else {
                        t0bVar.setSearchItemVisibility(t0bVar.y0() ? 8 : 4);
                        t0bVar.f0 = 0.0f;
                    }
                    t0bVar.L1(false);
                    t0bVar.o0 = (byte) 0;
                } else {
                    pza pzaVar = pzaVarArr[0];
                    pzaVarArr[0] = pzaVarArr[1];
                    pzaVarArr[1] = pzaVar;
                    pzaVar.setVisibility(8);
                    if (t7Var != null && t0bVar.o0 == 2) {
                        t0bVar.setSearchItemVisibility(t0bVar.y0() ? 8 : 4);
                    }
                    t0bVar.o0 = (byte) 0;
                    t0bVar.m1(1.0f, pzaVarArr[0].y);
                    t0bVar.Y0();
                    t0bVar.v1();
                }
                t0bVar.Z0 = false;
                t0bVar.n1 = false;
                t0bVar.m1 = false;
                t0bVar.setHeaderEnabled(true);
                t0bVar.z0.setEnabled(true);
                break;
        }
    }
}
