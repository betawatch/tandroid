// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class p9a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r9a b;

    public /* synthetic */ p9a(r9a r9aVar, byte b) {
        this.a = b;
        this.b = r9aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r9a r9aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                r9aVar.J = null;
                break;
            case 1:
                super.onAnimationEnd(animator);
                r9aVar.J = null;
                break;
            default:
                super.onAnimationEnd(animator);
                r9aVar.O = 0.0f;
                r9aVar.J = null;
                r9aVar.N = false;
                r9aVar.d(true, false);
                break;
        }
    }
}
