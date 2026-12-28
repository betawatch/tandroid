// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ase extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dse b;

    public /* synthetic */ ase(dse dseVar, byte b) {
        this.a = b;
        this.b = dseVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dse dseVar = this.b;
        switch (b) {
            case 0:
                dseVar.w = 0;
                dseVar.n.setVisibility(8);
                break;
            case 1:
                dseVar.w = 0;
                break;
            default:
                dseVar.J.setVisibility(8);
                break;
        }
    }
}
