// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rx0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rx0(Object obj, int i, int i2, byte b) {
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
                cy0 cy0Var = (cy0) obj;
                cy0Var.W = en2.f(1.0f, i2, i);
                cy0Var.h();
                break;
            case 1:
                vd5 vd5Var = (vd5) obj;
                vd5Var.P = i2;
                vd5Var.Q = i;
                vd5Var.J.setColorFilter(new PorterDuffColorFilter(vd5Var.P, PorterDuff.Mode.MULTIPLY));
                vd5Var.I.setColor(vd5Var.P);
                vd5Var.r.setColor(vd5Var.Q);
                vd5Var.N.d(en2.p(vd5Var.Q, 38));
                break;
            case 2:
                qe5 qe5Var = (qe5) obj;
                qe5Var.E0 = i2;
                qe5Var.F0 = i2;
                qe5Var.G0 = i;
                qe5Var.W.setColor(i);
                if (qe5Var.V > 0.0f) {
                    qe5Var.invalidate();
                    break;
                }
                break;
            default:
                if (i2 != i) {
                    ((neb) obj).Q(i2, i);
                    break;
                }
                break;
        }
    }
}
