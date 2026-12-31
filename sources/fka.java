// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fka extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tla b;

    public /* synthetic */ fka(tla tlaVar, byte b) {
        this.a = b;
        this.b = tlaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tla tlaVar = this.b;
        switch (b) {
            case 0:
                tlaVar.C0 = null;
                break;
            default:
                t7 t7Var = tlaVar.e0;
                tlaVar.Y0 = null;
                boolean z = tlaVar.b1;
                wka[] wkaVarArr = tlaVar.b0;
                if (z) {
                    wkaVarArr[1].setVisibility(8);
                    if (t7Var == null || tlaVar.q()) {
                        tlaVar.f0 = tlaVar.X(0.0f);
                        tlaVar.Q1(0.0f);
                    } else {
                        tlaVar.setSearchItemVisibility(tlaVar.z0() ? 8 : 4);
                        tlaVar.f0 = 0.0f;
                    }
                    tlaVar.M1(false);
                    tlaVar.o0 = (byte) 0;
                } else {
                    wka wkaVar = wkaVarArr[0];
                    wkaVarArr[0] = wkaVarArr[1];
                    wkaVarArr[1] = wkaVar;
                    wkaVar.setVisibility(8);
                    if (t7Var != null && tlaVar.o0 == 2) {
                        tlaVar.setSearchItemVisibility(tlaVar.z0() ? 8 : 4);
                    }
                    tlaVar.o0 = (byte) 0;
                    tlaVar.n1(1.0f, wkaVarArr[0].y);
                    tlaVar.Z0();
                    tlaVar.w1();
                }
                tlaVar.Z0 = false;
                tlaVar.n1 = false;
                tlaVar.m1 = false;
                tlaVar.setHeaderEnabled(true);
                tlaVar.z0.setEnabled(true);
                break;
        }
    }
}
