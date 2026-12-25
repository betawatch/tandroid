// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class nb6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wb6 b;

    public /* synthetic */ nb6(wb6 wb6Var, byte b) {
        this.a = b;
        this.b = wb6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wb6 wb6Var = this.b;
        switch (b) {
            case 0:
                wb6Var.O1.setTranslationY(0.0f);
                break;
            default:
                wb6Var.R1 = false;
                wb6Var.O1.setTranslationY(0.0f);
                wb6Var.e0();
                break;
        }
    }
}
