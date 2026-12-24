// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class qx0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qx0(Object obj, int i, int i2, byte b) {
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
                by0 by0Var = (by0) obj;
                by0Var.T = fp2.f(1.0f, i2, i);
                by0Var.i();
                break;
            case 1:
                og5 og5Var = (og5) obj;
                og5Var.M = i2;
                og5Var.N = i;
                og5Var.G.setColorFilter(new PorterDuffColorFilter(og5Var.M, PorterDuff.Mode.MULTIPLY));
                og5Var.F.setColor(og5Var.M);
                og5Var.r.setColor(og5Var.N);
                og5Var.K.d(fp2.p(og5Var.N, 38));
                break;
            case 2:
                jh5 jh5Var = (jh5) obj;
                jh5Var.B0 = i2;
                jh5Var.C0 = i2;
                jh5Var.D0 = i;
                jh5Var.T.setColor(i);
                if (jh5Var.S > 0.0f) {
                    jh5Var.invalidate();
                    break;
                }
                break;
            default:
                if (i2 != i) {
                    ((xnb) obj).Q(i2, i);
                    break;
                }
                break;
        }
    }
}
