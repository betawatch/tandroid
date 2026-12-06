// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lc5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ te5 b;
    public final /* synthetic */ td5 c;

    public /* synthetic */ lc5(td5 td5Var, te5 te5Var, byte b) {
        this.a = b;
        this.c = td5Var;
        this.b = te5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        td5 td5Var = this.c;
        te5 te5Var = this.b;
        switch (b) {
            case 0:
                if (te5Var.getParent() != null) {
                    td5Var.b.removeView(te5Var);
                    break;
                }
                break;
            default:
                if (te5Var.getParent() != null) {
                    td5Var.b.removeView(te5Var);
                    break;
                }
                break;
        }
    }
}
