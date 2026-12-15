// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class b56 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k56 b;

    public /* synthetic */ b56(k56 k56Var, byte b) {
        this.a = b;
        this.b = k56Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k56 k56Var = this.b;
        switch (b) {
            case 0:
                k56Var.K1.setTranslationY(0.0f);
                break;
            default:
                k56Var.N1 = false;
                k56Var.K1.setTranslationY(0.0f);
                k56Var.d0();
                break;
        }
    }
}
