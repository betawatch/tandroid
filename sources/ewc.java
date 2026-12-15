// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ewc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fwc b;

    public /* synthetic */ ewc(fwc fwcVar, byte b) {
        this.a = b;
        this.b = fwcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fwc fwcVar = this.b;
        switch (b) {
            case 0:
                fwcVar.b.setVisibility(8);
                break;
            default:
                fwcVar.c.setVisibility(8);
                break;
        }
    }
}
