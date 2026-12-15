// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class b68 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c68 b;

    public /* synthetic */ b68(c68 c68Var, byte b) {
        this.a = b;
        this.b = c68Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        c68 c68Var = this.b;
        switch (b) {
            case 0:
                c68Var.K = null;
                c68Var.f.f(new j38(this, (byte) 1));
                break;
            default:
                c68Var.f.f(new j38(this, (byte) 2));
                break;
        }
    }
}
