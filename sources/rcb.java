// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rcb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ scb b;

    public /* synthetic */ rcb(scb scbVar, byte b) {
        this.a = b;
        this.b = scbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        scb scbVar = this.b;
        switch (b) {
            case 0:
                scbVar.s.setVisibility(8);
                break;
            case 1:
                scbVar.s.setVisibility(8);
                break;
            default:
                scbVar.s.setVisibility(8);
                break;
        }
    }
}
