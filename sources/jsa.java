// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class jsa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kua b;

    public /* synthetic */ jsa(kua kuaVar, byte b) {
        this.a = b;
        this.b = kuaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kua kuaVar = this.b;
        switch (b) {
            case 0:
                kuaVar.z0 = null;
                break;
            default:
                t7 t7Var = kuaVar.b0;
                kuaVar.V0 = null;
                boolean z = kuaVar.Y0;
                gta[] gtaVarArr = kuaVar.V;
                if (z) {
                    gtaVarArr[1].setVisibility(8);
                    if (t7Var == null || kuaVar.q()) {
                        kuaVar.c0 = kuaVar.W(0.0f);
                        kuaVar.P1(0.0f);
                    } else {
                        kuaVar.setSearchItemVisibility(kuaVar.y0() ? 8 : 4);
                        kuaVar.c0 = 0.0f;
                    }
                    kuaVar.L1(false);
                    kuaVar.l0 = (byte) 0;
                } else {
                    gta gtaVar = gtaVarArr[0];
                    gtaVarArr[0] = gtaVarArr[1];
                    gtaVarArr[1] = gtaVar;
                    gtaVar.setVisibility(8);
                    if (t7Var != null && kuaVar.l0 == 2) {
                        kuaVar.setSearchItemVisibility(kuaVar.y0() ? 8 : 4);
                    }
                    kuaVar.l0 = (byte) 0;
                    kuaVar.m1(1.0f, gtaVarArr[0].y);
                    kuaVar.Y0();
                    kuaVar.v1();
                }
                kuaVar.W0 = false;
                kuaVar.k1 = false;
                kuaVar.j1 = false;
                kuaVar.setHeaderEnabled(true);
                kuaVar.w0.setEnabled(true);
                break;
        }
    }
}
