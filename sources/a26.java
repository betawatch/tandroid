// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class a26 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j26 b;

    public /* synthetic */ a26(j26 j26Var, byte b) {
        this.a = b;
        this.b = j26Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j26 j26Var = this.b;
        switch (b) {
            case 0:
                j26Var.O1.setTranslationY(0.0f);
                break;
            default:
                j26Var.R1 = false;
                j26Var.O1.setTranslationY(0.0f);
                j26Var.d0();
                break;
        }
    }
}
