// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class hj5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj5 b;

    public /* synthetic */ hj5(lj5 lj5Var, byte b) {
        this.a = b;
        this.b = lj5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lj5 lj5Var = this.b;
        switch (b) {
            case 0:
                lj5Var.d = null;
                tb5 tb5Var = new tb5(this, (byte) 11);
                lj5Var.e = tb5Var;
                gl.e3(tb5Var, lj5Var.w);
                break;
            default:
                lj5Var.setVisibility(4);
                lj5Var.c = null;
                lj5Var.d = null;
                break;
        }
    }
}
