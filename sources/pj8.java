// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pj8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qj8 b;

    public /* synthetic */ pj8(qj8 qj8Var, byte b) {
        this.a = b;
        this.b = qj8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qj8 qj8Var = this.b;
        switch (b) {
            case 0:
                qj8Var.h = false;
                qj8Var.a = qj8Var.c;
                qj8Var.invalidate();
                int i = qj8Var.N;
                if (i >= 0) {
                    qj8Var.b(i);
                    qj8Var.N = -1;
                    break;
                }
                break;
            default:
                qj8Var.n = false;
                qj8Var.h = false;
                qj8Var.invalidate();
                int i2 = qj8Var.N;
                if (i2 >= 0) {
                    qj8Var.b(i2);
                    qj8Var.N = -1;
                }
                qj8Var.a();
                break;
        }
    }
}
