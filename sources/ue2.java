// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ue2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bf2 b;

    public /* synthetic */ ue2(bf2 bf2Var, byte b) {
        this.a = b;
        this.b = bf2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bf2 bf2Var = this.b;
        switch (b) {
            case 0:
                bf2Var.W5.O0 = true;
                bf2Var.invalidate();
                break;
            default:
                bf2Var.setSelectedBackgroundProgress(0.0f);
                break;
        }
    }
}
