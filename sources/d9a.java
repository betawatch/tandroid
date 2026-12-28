// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class d9a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f9a b;

    public /* synthetic */ d9a(f9a f9aVar, byte b) {
        this.a = b;
        this.b = f9aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        f9a f9aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                f9aVar.K = null;
                break;
            case 1:
                super.onAnimationEnd(animator);
                f9aVar.K = null;
                break;
            default:
                super.onAnimationEnd(animator);
                f9aVar.P = 0.0f;
                f9aVar.K = null;
                f9aVar.O = false;
                f9aVar.d(true, false);
                break;
        }
    }
}
