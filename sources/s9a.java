// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class s9a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u9a b;

    public /* synthetic */ s9a(u9a u9aVar, byte b) {
        this.a = b;
        this.b = u9aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        u9a u9aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                u9aVar.J = null;
                break;
            case 1:
                super.onAnimationEnd(animator);
                u9aVar.J = null;
                break;
            default:
                super.onAnimationEnd(animator);
                u9aVar.O = 0.0f;
                u9aVar.J = null;
                u9aVar.N = false;
                u9aVar.d(true, false);
                break;
        }
    }
}
