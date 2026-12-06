// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lh3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sh3 b;

    public /* synthetic */ lh3(sh3 sh3Var, byte b) {
        this.a = b;
        this.b = sh3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sh3 sh3Var = this.b;
        switch (b) {
            case 0:
                sh3Var.V3 = 1.0f;
                sh3Var.Y3 = null;
                sh3Var.Z3 = null;
                sh3Var.a4 = null;
                sh3Var.invalidate();
                break;
            case 1:
                sh3Var.W3 = 1.0f;
                sh3Var.invalidate();
                break;
            default:
                int i = (sh3Var.S2 ? 1 : 0) + (sh3Var.Q2 ? 2 : 0) + (sh3Var.R2 ? 4 : 0);
                int i2 = sh3Var.v4;
                if (i2 != i) {
                    sh3Var.H(i2, i);
                } else {
                    sh3Var.z4 = false;
                    sh3Var.x4 = i2;
                }
                sh3Var.invalidate();
                break;
        }
    }
}
