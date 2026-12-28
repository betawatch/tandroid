// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fjf extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gjf b;

    public /* synthetic */ fjf(gjf gjfVar, byte b) {
        this.a = b;
        this.b = gjfVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gjf gjfVar = this.b;
        switch (b) {
            case 0:
                gjfVar.b.setVisibility(8);
                break;
            default:
                gjfVar.c.setVisibility(8);
                break;
        }
    }
}
