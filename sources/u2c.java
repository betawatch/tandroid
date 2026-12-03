// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class u2c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v2c b;

    public /* synthetic */ u2c(v2c v2cVar, byte b) {
        this.a = b;
        this.b = v2cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v2c v2cVar = this.b;
        switch (b) {
            case 0:
                v2cVar.b.s.setVisibility(8);
                break;
            default:
                v2cVar.b.a.setVisibility(8);
                break;
        }
    }
}
