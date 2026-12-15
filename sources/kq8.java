// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class kq8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rq8 b;

    public /* synthetic */ kq8(rq8 rq8Var, byte b) {
        this.a = b;
        this.b = rq8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rq8 rq8Var = this.b;
        switch (b) {
            case 0:
                rq8Var.S.setTranslationY(0.0f);
                break;
            case 1:
                rq8Var.S.setTranslationY(0.0f);
                break;
            default:
                rq8Var.S.setTranslationY(0.0f);
                rq8Var.o0();
                break;
        }
    }
}
