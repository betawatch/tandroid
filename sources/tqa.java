// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class tqa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nsa b;

    public /* synthetic */ tqa(nsa nsaVar, byte b) {
        this.a = b;
        this.b = nsaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nsa nsaVar = this.b;
        switch (b) {
            case 0:
                nsaVar.C0 = null;
                break;
            default:
                r7 r7Var = nsaVar.e0;
                nsaVar.Y0 = null;
                boolean z = nsaVar.b1;
                lra[] lraVarArr = nsaVar.b0;
                if (z) {
                    lraVarArr[1].setVisibility(8);
                    if (r7Var == null || nsaVar.q()) {
                        nsaVar.f0 = nsaVar.X(0.0f);
                        nsaVar.Q1(0.0f);
                    } else {
                        nsaVar.setSearchItemVisibility(nsaVar.z0() ? 8 : 4);
                        nsaVar.f0 = 0.0f;
                    }
                    nsaVar.M1(false);
                    nsaVar.o0 = (byte) 0;
                } else {
                    lra lraVar = lraVarArr[0];
                    lraVarArr[0] = lraVarArr[1];
                    lraVarArr[1] = lraVar;
                    lraVar.setVisibility(8);
                    if (r7Var != null && nsaVar.o0 == 2) {
                        nsaVar.setSearchItemVisibility(nsaVar.z0() ? 8 : 4);
                    }
                    nsaVar.o0 = (byte) 0;
                    nsaVar.n1(1.0f, lraVarArr[0].y);
                    nsaVar.Z0();
                    nsaVar.w1();
                }
                nsaVar.Z0 = false;
                nsaVar.n1 = false;
                nsaVar.m1 = false;
                nsaVar.setHeaderEnabled(true);
                nsaVar.z0.setEnabled(true);
                break;
        }
    }
}
