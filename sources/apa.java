// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class apa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uqa b;

    public /* synthetic */ apa(uqa uqaVar, byte b) {
        this.a = b;
        this.b = uqaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uqa uqaVar = this.b;
        switch (b) {
            case 0:
                uqaVar.C0 = null;
                break;
            default:
                r7 r7Var = uqaVar.e0;
                uqaVar.Y0 = null;
                boolean z = uqaVar.b1;
                spa[] spaVarArr = uqaVar.b0;
                if (z) {
                    spaVarArr[1].setVisibility(8);
                    if (r7Var == null || uqaVar.q()) {
                        uqaVar.f0 = uqaVar.X(0.0f);
                        uqaVar.Q1(0.0f);
                    } else {
                        uqaVar.setSearchItemVisibility(uqaVar.z0() ? 8 : 4);
                        uqaVar.f0 = 0.0f;
                    }
                    uqaVar.M1(false);
                    uqaVar.o0 = (byte) 0;
                } else {
                    spa spaVar = spaVarArr[0];
                    spaVarArr[0] = spaVarArr[1];
                    spaVarArr[1] = spaVar;
                    spaVar.setVisibility(8);
                    if (r7Var != null && uqaVar.o0 == 2) {
                        uqaVar.setSearchItemVisibility(uqaVar.z0() ? 8 : 4);
                    }
                    uqaVar.o0 = (byte) 0;
                    uqaVar.n1(1.0f, spaVarArr[0].y);
                    uqaVar.Z0();
                    uqaVar.w1();
                }
                uqaVar.Z0 = false;
                uqaVar.n1 = false;
                uqaVar.m1 = false;
                uqaVar.setHeaderEnabled(true);
                uqaVar.z0.setEnabled(true);
                break;
        }
    }
}
