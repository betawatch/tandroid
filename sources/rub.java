// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class rub extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ tub c;

    public /* synthetic */ rub(tub tubVar, int i, byte b) {
        this.a = b;
        this.c = tubVar;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        tub tubVar = this.c;
        switch (b) {
            case 0:
                tubVar.r = 0;
                tubVar.setBackgroundColor(i);
                tubVar.invalidate();
                break;
            default:
                tubVar.setBackgroundColor(i);
                tubVar.r = 0;
                tubVar.invalidate();
                break;
        }
    }
}
