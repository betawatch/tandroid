// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class f61 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g61 b;

    public /* synthetic */ f61(g61 g61Var, byte b) {
        this.a = b;
        this.b = g61Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g61 g61Var = this.b;
        switch (b) {
            case 0:
                g61Var.N = false;
                g61Var.e.t(null, false, true);
                break;
            default:
                g61Var.U = 1.0f;
                g61Var.invalidate();
                break;
        }
    }
}
