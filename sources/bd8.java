// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bd8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cd8 b;

    public /* synthetic */ bd8(cd8 cd8Var, byte b) {
        this.a = b;
        this.b = cd8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cd8 cd8Var = this.b;
        switch (b) {
            case 0:
                cd8Var.K = null;
                cd8Var.f.f(new e28(this, (byte) 9));
                break;
            default:
                cd8Var.f.f(new e28(this, (byte) 10));
                break;
        }
    }
}
