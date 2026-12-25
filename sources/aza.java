// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class aza extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a1b b;

    public /* synthetic */ aza(a1b a1bVar, byte b) {
        this.a = b;
        this.b = a1bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a1b a1bVar = this.b;
        switch (b) {
            case 0:
                a1bVar.C0 = null;
                break;
            default:
                t7 t7Var = a1bVar.e0;
                a1bVar.Y0 = null;
                boolean z = a1bVar.b1;
                wza[] wzaVarArr = a1bVar.b0;
                if (z) {
                    wzaVarArr[1].setVisibility(8);
                    if (t7Var == null || a1bVar.q()) {
                        a1bVar.f0 = a1bVar.W(0.0f);
                        a1bVar.P1(0.0f);
                    } else {
                        a1bVar.setSearchItemVisibility(a1bVar.y0() ? 8 : 4);
                        a1bVar.f0 = 0.0f;
                    }
                    a1bVar.L1(false);
                    a1bVar.o0 = (byte) 0;
                } else {
                    wza wzaVar = wzaVarArr[0];
                    wzaVarArr[0] = wzaVarArr[1];
                    wzaVarArr[1] = wzaVar;
                    wzaVar.setVisibility(8);
                    if (t7Var != null && a1bVar.o0 == 2) {
                        a1bVar.setSearchItemVisibility(a1bVar.y0() ? 8 : 4);
                    }
                    a1bVar.o0 = (byte) 0;
                    a1bVar.m1(1.0f, wzaVarArr[0].y);
                    a1bVar.Y0();
                    a1bVar.v1();
                }
                a1bVar.Z0 = false;
                a1bVar.n1 = false;
                a1bVar.m1 = false;
                a1bVar.setHeaderEnabled(true);
                a1bVar.z0.setEnabled(true);
                break;
        }
    }
}
