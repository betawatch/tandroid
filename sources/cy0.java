// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cy0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cy0(Object obj, int i, int i2, byte b) {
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
                ny0 ny0Var = (ny0) obj;
                ny0Var.W = ro2.f(1.0f, i2, i);
                ny0Var.h();
                break;
            case 1:
                qg5 qg5Var = (qg5) obj;
                qg5Var.P = i2;
                qg5Var.Q = i;
                qg5Var.J.setColorFilter(new PorterDuffColorFilter(qg5Var.P, PorterDuff.Mode.MULTIPLY));
                qg5Var.I.setColor(qg5Var.P);
                qg5Var.r.setColor(qg5Var.Q);
                qg5Var.N.d(ro2.p(qg5Var.Q, 38));
                break;
            case 2:
                lh5 lh5Var = (lh5) obj;
                lh5Var.E0 = i2;
                lh5Var.F0 = i2;
                lh5Var.G0 = i;
                lh5Var.W.setColor(i);
                if (lh5Var.V > 0.0f) {
                    lh5Var.invalidate();
                    break;
                }
                break;
            default:
                if (i2 != i) {
                    ((xjb) obj).Q(i2, i);
                    break;
                }
                break;
        }
    }
}
