// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bve extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eve b;

    public /* synthetic */ bve(eve eveVar, byte b) {
        this.a = b;
        this.b = eveVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        eve eveVar = this.b;
        switch (b) {
            case 0:
                eveVar.w = 0;
                eveVar.n.setVisibility(8);
                break;
            case 1:
                eveVar.w = 0;
                break;
            default:
                eveVar.J.setVisibility(8);
                break;
        }
    }
}
