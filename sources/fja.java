// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fja extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hja b;

    public /* synthetic */ fja(hja hjaVar, byte b) {
        this.a = b;
        this.b = hjaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hja hjaVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                hjaVar.K = null;
                break;
            case 1:
                super.onAnimationEnd(animator);
                hjaVar.K = null;
                break;
            default:
                super.onAnimationEnd(animator);
                hjaVar.P = 0.0f;
                hjaVar.K = null;
                hjaVar.O = false;
                hjaVar.d(true, false);
                break;
        }
    }
}
