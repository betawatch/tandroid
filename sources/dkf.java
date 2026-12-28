// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dkf extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fkf b;

    public /* synthetic */ dkf(fkf fkfVar, byte b) {
        this.a = b;
        this.b = fkfVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fkf fkfVar = this.b;
        switch (b) {
            case 0:
                fkfVar.r = 0;
                fkfVar.invalidate();
                break;
            default:
                fkfVar.s = 0;
                fkfVar.invalidate();
                break;
        }
    }
}
