// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rc5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe5 b;
    public final /* synthetic */ rd5 c;

    public /* synthetic */ rc5(rd5 rd5Var, qe5 qe5Var, byte b) {
        this.a = b;
        this.c = rd5Var;
        this.b = qe5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rd5 rd5Var = this.c;
        qe5 qe5Var = this.b;
        switch (b) {
            case 0:
                if (qe5Var.getParent() != null) {
                    rd5Var.b.removeView(qe5Var);
                    break;
                }
                break;
            default:
                if (qe5Var.getParent() != null) {
                    rd5Var.b.removeView(qe5Var);
                    break;
                }
                break;
        }
    }
}
