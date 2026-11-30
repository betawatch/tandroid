// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class nzb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rzb b;

    public /* synthetic */ nzb(rzb rzbVar, byte b) {
        this.a = b;
        this.b = rzbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rzb rzbVar = this.b;
        switch (b) {
            case 0:
                rzbVar.w = 0;
                rzbVar.n.setVisibility(8);
                break;
            case 1:
                rzbVar.w = 0;
                break;
            default:
                rzbVar.G.setVisibility(8);
                break;
        }
    }
}
