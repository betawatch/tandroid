// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class upc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wpc b;

    public /* synthetic */ upc(wpc wpcVar, byte b) {
        this.a = b;
        this.b = wpcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wpc wpcVar = this.b;
        switch (b) {
            case 0:
                wpcVar.r = 0;
                wpcVar.invalidate();
                break;
            default:
                wpcVar.s = 0;
                wpcVar.invalidate();
                break;
        }
    }
}
