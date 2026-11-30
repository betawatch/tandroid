// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jnb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ lnb c;

    public /* synthetic */ jnb(lnb lnbVar, int i, byte b) {
        this.a = b;
        this.c = lnbVar;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        lnb lnbVar = this.c;
        switch (b) {
            case 0:
                lnbVar.r = 0;
                lnbVar.setBackgroundColor(i);
                lnbVar.invalidate();
                break;
            default:
                lnbVar.setBackgroundColor(i);
                lnbVar.r = 0;
                lnbVar.invalidate();
                break;
        }
    }
}
