// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class uu4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yu4 b;

    public /* synthetic */ uu4(yu4 yu4Var, byte b) {
        this.a = b;
        this.b = yu4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                q28.f(aee.w0).d(new ap4(this, (byte) 10));
                break;
            default:
                q28.f(aee.w0).d(new ap4(this, (byte) 11));
                break;
        }
    }
}
