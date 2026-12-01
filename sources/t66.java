// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class t66 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u66 b;
    public final /* synthetic */ v66 c;

    public /* synthetic */ t66(v66 v66Var, u66 u66Var, byte b) {
        this.a = b;
        this.c = v66Var;
        this.b = u66Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v66 v66Var = this.c;
        u66 u66Var = this.b;
        switch (b) {
            case 0:
                u66Var.f = null;
                v66Var.a();
                break;
            default:
                u66Var.f = null;
                v66Var.a();
                break;
        }
    }
}
