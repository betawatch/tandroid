// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nx0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ nx0(Object obj, int i, int i2, byte b) {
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
                xx0 xx0Var = (xx0) obj;
                xx0Var.W = im2.f(1.0f, i2, i);
                xx0Var.i();
                break;
            case 1:
                zb5 zb5Var = (zb5) obj;
                zb5Var.P = i2;
                zb5Var.Q = i;
                zb5Var.J.setColorFilter(new PorterDuffColorFilter(zb5Var.P, PorterDuff.Mode.MULTIPLY));
                zb5Var.I.setColor(zb5Var.P);
                zb5Var.r.setColor(zb5Var.Q);
                zb5Var.N.d(im2.p(zb5Var.Q, 38));
                break;
            case 2:
                uc5 uc5Var = (uc5) obj;
                uc5Var.E0 = i2;
                uc5Var.F0 = i2;
                uc5Var.G0 = i;
                uc5Var.W.setColor(i);
                if (uc5Var.V > 0.0f) {
                    uc5Var.invalidate();
                    break;
                }
                break;
            default:
                if (i2 != i) {
                    ((e9b) obj).Q(i2, i);
                    break;
                }
                break;
        }
    }
}
