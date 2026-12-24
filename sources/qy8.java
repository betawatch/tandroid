// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qy8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xy8 b;

    public /* synthetic */ qy8(xy8 xy8Var, byte b) {
        this.a = b;
        this.b = xy8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xy8 xy8Var = this.b;
        switch (b) {
            case 0:
                xy8Var.V.setTranslationY(0.0f);
                break;
            case 1:
                xy8Var.V.setTranslationY(0.0f);
                break;
            default:
                xy8Var.V.setTranslationY(0.0f);
                xy8Var.u0();
                break;
        }
    }
}
