// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class cz0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cz0(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.d;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                nz0 nz0Var = (nz0) obj;
                nz0Var.W = gr2.f(1.0f, i2, i);
                nz0Var.h();
                break;
            case 1:
                ul5 ul5Var = (ul5) obj;
                ul5Var.P = i2;
                ul5Var.Q = i;
                ul5Var.J.setColorFilter(new PorterDuffColorFilter(ul5Var.P, PorterDuff.Mode.MULTIPLY));
                ul5Var.I.setColor(ul5Var.P);
                ul5Var.r.setColor(ul5Var.Q);
                ul5Var.N.d(gr2.p(ul5Var.Q, 38));
                break;
            case 2:
                pm5 pm5Var = (pm5) obj;
                pm5Var.E0 = i2;
                pm5Var.F0 = i2;
                pm5Var.G0 = i;
                pm5Var.W.setColor(i);
                if (pm5Var.V > 0.0f) {
                    pm5Var.invalidate();
                    break;
                }
                break;
            default:
                if (i2 != i) {
                    ((lvb) obj).Q(i2, i);
                    break;
                }
                break;
        }
    }
}
