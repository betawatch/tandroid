// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class tma extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uoa b;

    public /* synthetic */ tma(uoa uoaVar, byte b) {
        this.a = b;
        this.b = uoaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uoa uoaVar = this.b;
        switch (b) {
            case 0:
                uoaVar.O0 = null;
                break;
            default:
                r7 r7Var = uoaVar.q0;
                uoaVar.i1 = null;
                boolean z = uoaVar.l1;
                ona[] onaVarArr = uoaVar.n0;
                if (z) {
                    onaVarArr[1].setVisibility(8);
                    if (r7Var == null || uoaVar.q()) {
                        uoaVar.r0 = uoaVar.V(0.0f);
                        uoaVar.K1(0.0f);
                    } else {
                        uoaVar.setSearchItemVisibility(uoaVar.s0() ? 8 : 4);
                        uoaVar.r0 = 0.0f;
                    }
                    uoaVar.G1(false);
                    uoaVar.A0 = (byte) 0;
                } else {
                    ona onaVar = onaVarArr[0];
                    onaVarArr[0] = onaVarArr[1];
                    onaVarArr[1] = onaVar;
                    onaVar.setVisibility(8);
                    if (r7Var != null && uoaVar.A0 == 2) {
                        uoaVar.setSearchItemVisibility(uoaVar.s0() ? 8 : 4);
                    }
                    uoaVar.A0 = (byte) 0;
                    uoaVar.g1(1.0f, onaVarArr[0].F);
                    uoaVar.S0();
                    uoaVar.q1();
                }
                uoaVar.j1 = false;
                uoaVar.B1 = false;
                uoaVar.A1 = false;
                uoaVar.setHeaderEnabled(true);
                uoaVar.L0.setEnabled(true);
                break;
        }
    }
}
