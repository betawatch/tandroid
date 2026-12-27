// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gmb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hmb b;

    public /* synthetic */ gmb(hmb hmbVar, byte b) {
        this.a = b;
        this.b = hmbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hmb hmbVar = this.b;
        switch (b) {
            case 0:
                hmbVar.s.setVisibility(8);
                break;
            case 1:
                hmbVar.s.setVisibility(8);
                break;
            default:
                hmbVar.s.setVisibility(8);
                break;
        }
    }
}
