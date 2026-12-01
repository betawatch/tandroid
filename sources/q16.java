// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class q16 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z16 b;

    public /* synthetic */ q16(z16 z16Var, byte b) {
        this.a = b;
        this.b = z16Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z16 z16Var = this.b;
        switch (b) {
            case 0:
                z16Var.Z1.setTranslationY(0.0f);
                break;
            default:
                z16Var.c2 = false;
                z16Var.Z1.setTranslationY(0.0f);
                z16Var.k0();
                break;
        }
    }
}
