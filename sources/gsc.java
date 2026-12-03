// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class gsc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hsc b;

    public /* synthetic */ gsc(hsc hscVar, byte b) {
        this.a = b;
        this.b = hscVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hsc hscVar = this.b;
        switch (b) {
            case 0:
                hscVar.b.setVisibility(8);
                break;
            default:
                hscVar.c.setVisibility(8);
                break;
        }
    }
}
