// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class u14 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ x34 c;

    public /* synthetic */ u14(x34 x34Var, boolean z, byte b) {
        this.a = b;
        this.c = x34Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        x34 x34Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    x34Var.y.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    x34Var.E.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
