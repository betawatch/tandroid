// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qx8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xx8 b;

    public /* synthetic */ qx8(xx8 xx8Var, byte b) {
        this.a = b;
        this.b = xx8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xx8 xx8Var = this.b;
        switch (b) {
            case 0:
                xx8Var.V.setTranslationY(0.0f);
                break;
            case 1:
                xx8Var.V.setTranslationY(0.0f);
                break;
            default:
                xx8Var.V.setTranslationY(0.0f);
                xx8Var.v0();
                break;
        }
    }
}
