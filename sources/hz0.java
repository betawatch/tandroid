// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class hz0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hz0(Object obj, int i, int i2, byte b) {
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
                sz0 sz0Var = (sz0) obj;
                sz0Var.W = or2.f(1.0f, i2, i);
                sz0Var.h();
                break;
            case 1:
                dm5 dm5Var = (dm5) obj;
                dm5Var.P = i2;
                dm5Var.Q = i;
                dm5Var.J.setColorFilter(new PorterDuffColorFilter(dm5Var.P, PorterDuff.Mode.MULTIPLY));
                dm5Var.I.setColor(dm5Var.P);
                dm5Var.r.setColor(dm5Var.Q);
                dm5Var.N.d(or2.p(dm5Var.Q, 38));
                break;
            case 2:
                ym5 ym5Var = (ym5) obj;
                ym5Var.E0 = i2;
                ym5Var.F0 = i2;
                ym5Var.G0 = i;
                ym5Var.W.setColor(i);
                if (ym5Var.V > 0.0f) {
                    ym5Var.invalidate();
                    break;
                }
                break;
            default:
                if (i2 != i) {
                    ((svb) obj).Q(i2, i);
                    break;
                }
                break;
        }
    }
}
