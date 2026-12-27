// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lx8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sx8 b;

    public /* synthetic */ lx8(sx8 sx8Var, byte b) {
        this.a = b;
        this.b = sx8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sx8 sx8Var = this.b;
        switch (b) {
            case 0:
                sx8Var.V.setTranslationY(0.0f);
                break;
            case 1:
                sx8Var.V.setTranslationY(0.0f);
                break;
            default:
                sx8Var.V.setTranslationY(0.0f);
                sx8Var.v0();
                break;
        }
    }
}
