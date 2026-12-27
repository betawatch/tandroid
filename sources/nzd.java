// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nzd extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rzd b;

    public /* synthetic */ nzd(rzd rzdVar, byte b) {
        this.a = b;
        this.b = rzdVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rzd rzdVar = this.b;
        switch (b) {
            case 0:
                rzdVar.w = 0;
                rzdVar.n.setVisibility(8);
                break;
            case 1:
                rzdVar.w = 0;
                break;
            default:
                rzdVar.J.setVisibility(8);
                break;
        }
    }
}
