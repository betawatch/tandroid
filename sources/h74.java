// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class h74 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ j94 c;

    public /* synthetic */ h74(j94 j94Var, boolean z, byte b) {
        this.a = b;
        this.c = j94Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j94 j94Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    j94Var.y.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    j94Var.H.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
