// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pfa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yga b;

    public /* synthetic */ pfa(yga ygaVar, byte b) {
        this.a = b;
        this.b = ygaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yga ygaVar = this.b;
        switch (b) {
            case 0:
                ygaVar.C0 = null;
                break;
            default:
                t7 t7Var = ygaVar.e0;
                ygaVar.Y0 = null;
                boolean z = ygaVar.b1;
                ega[] egaVarArr = ygaVar.b0;
                if (z) {
                    egaVarArr[1].setVisibility(8);
                    if (t7Var == null || ygaVar.q()) {
                        ygaVar.f0 = ygaVar.X(0.0f);
                        ygaVar.Q1(0.0f);
                    } else {
                        ygaVar.setSearchItemVisibility(ygaVar.z0() ? 8 : 4);
                        ygaVar.f0 = 0.0f;
                    }
                    ygaVar.M1(false);
                    ygaVar.o0 = (byte) 0;
                } else {
                    ega egaVar = egaVarArr[0];
                    egaVarArr[0] = egaVarArr[1];
                    egaVarArr[1] = egaVar;
                    egaVar.setVisibility(8);
                    if (t7Var != null && ygaVar.o0 == 2) {
                        ygaVar.setSearchItemVisibility(ygaVar.z0() ? 8 : 4);
                    }
                    ygaVar.o0 = (byte) 0;
                    ygaVar.n1(1.0f, egaVarArr[0].y);
                    ygaVar.Z0();
                    ygaVar.w1();
                }
                ygaVar.Z0 = false;
                ygaVar.n1 = false;
                ygaVar.m1 = false;
                ygaVar.setHeaderEnabled(true);
                ygaVar.z0.setEnabled(true);
                break;
        }
    }
}
