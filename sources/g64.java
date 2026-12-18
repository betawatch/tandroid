// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class g64 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ i84 c;

    public /* synthetic */ g64(i84 i84Var, boolean z, byte b) {
        this.a = b;
        this.c = i84Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i84 i84Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    i84Var.y.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    i84Var.H.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
