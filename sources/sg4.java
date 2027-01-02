// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sg4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg4 b;

    public /* synthetic */ sg4(yg4 yg4Var, byte b) {
        this.a = b;
        this.b = yg4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yg4 yg4Var = this.b;
        switch (b) {
            case 0:
                if (yg4Var.G0 == animator) {
                    yg4Var.G0 = null;
                    break;
                }
                break;
            default:
                yg4Var.c0 = yg4Var.h0;
                yg4Var.g0 = yg4Var.k0;
                yg4Var.d0 = yg4Var.i0;
                yg4Var.e0 = yg4Var.j0;
                yg4Var.h0 = -1;
                yg4Var.i0 = -1;
                yg4Var.j0 = -1;
                yg4Var.k0 = -1;
                break;
        }
    }
}
