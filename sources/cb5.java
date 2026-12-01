// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class cb5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ld5 b;
    public final /* synthetic */ jc5 c;

    public /* synthetic */ cb5(jc5 jc5Var, ld5 ld5Var, byte b) {
        this.a = b;
        this.c = jc5Var;
        this.b = ld5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jc5 jc5Var = this.c;
        ld5 ld5Var = this.b;
        switch (b) {
            case 0:
                if (ld5Var.getParent() != null) {
                    jc5Var.b.removeView(ld5Var);
                    break;
                }
                break;
            default:
                if (ld5Var.getParent() != null) {
                    jc5Var.b.removeView(ld5Var);
                    break;
                }
                break;
        }
    }
}
