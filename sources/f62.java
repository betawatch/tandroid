// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class f62 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ g62 b;

    public f62(g62 g62Var) {
        this.b = g62Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g62 g62Var = this.b;
        switch (b) {
            case 0:
                ((i62) g62Var.d).Y.e();
                break;
            default:
                js4 js4Var = g62Var.b;
                js4Var.setAlpha(1.0f);
                nn9.w0(js4Var);
                ((i62) g62Var.d).b0.N.removeView(js4Var);
                break;
        }
    }

    public f62(g62 g62Var, nn9 nn9Var) {
        this.b = g62Var;
    }
}
