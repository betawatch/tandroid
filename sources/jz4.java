// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jz4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kz4 b;

    public /* synthetic */ jz4(kz4 kz4Var, byte b) {
        this.a = b;
        this.b = kz4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kz4 kz4Var = this.b;
        switch (b) {
            case 0:
                q28.f(kz4Var.r.a).j(kz4Var.f);
                kz4Var.requestLayout();
                break;
            default:
                kz4Var.d = null;
                kz4Var.a = null;
                kz4Var.b = false;
                break;
        }
    }
}
