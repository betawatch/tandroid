// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class oab extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pab b;

    public /* synthetic */ oab(pab pabVar, byte b) {
        this.a = b;
        this.b = pabVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pab pabVar = this.b;
        switch (b) {
            case 0:
                pabVar.H = 1.0f;
                pabVar.invalidate();
                pabVar.K = null;
                break;
            case 1:
                pabVar.m(((Float) pabVar.w.getAnimatedValue()).floatValue());
                pabVar.w = null;
                break;
            default:
                super.onAnimationEnd(animator);
                pabVar.J = null;
                break;
        }
    }
}
