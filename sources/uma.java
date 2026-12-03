// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class uma extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uoa b;

    public /* synthetic */ uma(uoa uoaVar, byte b) {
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
                pna[] pnaVarArr = uoaVar.n0;
                if (z) {
                    pnaVarArr[1].setVisibility(8);
                    if (r7Var == null || uoaVar.s()) {
                        uoaVar.r0 = uoaVar.X(0.0f);
                        uoaVar.P1(0.0f);
                    } else {
                        uoaVar.setSearchItemVisibility(uoaVar.w0() ? 8 : 4);
                        uoaVar.r0 = 0.0f;
                    }
                    uoaVar.L1(false);
                    uoaVar.A0 = (byte) 0;
                } else {
                    pna pnaVar = pnaVarArr[0];
                    pnaVarArr[0] = pnaVarArr[1];
                    pnaVarArr[1] = pnaVar;
                    pnaVar.setVisibility(8);
                    if (r7Var != null && uoaVar.A0 == 2) {
                        uoaVar.setSearchItemVisibility(uoaVar.w0() ? 8 : 4);
                    }
                    uoaVar.A0 = (byte) 0;
                    uoaVar.k1(1.0f, pnaVarArr[0].F);
                    uoaVar.W0();
                    uoaVar.u1();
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
