// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rc5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ td5 b;

    public /* synthetic */ rc5(td5 td5Var, byte b) {
        this.a = b;
        this.b = td5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        td5 td5Var = this.b;
        switch (b) {
            case 0:
                td5Var.K1.setVisibility(4);
                td5Var.L1.setVisibility(4);
                td5Var.J1.setVisibility(4);
                break;
            default:
                td5Var.W1 = null;
                break;
        }
    }
}
