// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                nz0Var.W = fr2.f(1.0f, i2, i);
                nz0Var.h();
                break;
            case 1:
                sl5 sl5Var = (sl5) obj;
                sl5Var.P = i2;
                sl5Var.Q = i;
                sl5Var.J.setColorFilter(new PorterDuffColorFilter(sl5Var.P, PorterDuff.Mode.MULTIPLY));
                sl5Var.I.setColor(sl5Var.P);
                sl5Var.r.setColor(sl5Var.Q);
                sl5Var.N.d(fr2.p(sl5Var.Q, 38));
                break;
            case 2:
                nm5 nm5Var = (nm5) obj;
                nm5Var.E0 = i2;
                nm5Var.F0 = i2;
                nm5Var.G0 = i;
                nm5Var.W.setColor(i);
                if (nm5Var.V > 0.0f) {
                    nm5Var.invalidate();
                    break;
                }
                break;
            default:
                if (i2 != i) {
                    ((nub) obj).Q(i2, i);
                    break;
                }
                break;
        }
    }
}
