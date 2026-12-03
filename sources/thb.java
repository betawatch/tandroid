// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class thb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vhb b;

    public /* synthetic */ thb(vhb vhbVar, byte b) {
        this.a = b;
        this.b = vhbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vhb vhbVar = this.b;
        switch (b) {
            case 0:
                hib hibVar = vhbVar.C0;
                hibVar.Y = 0.0f;
                hibVar.V();
                break;
            default:
                hib hibVar2 = vhbVar.C0;
                hibVar2.X = 0.0f;
                hibVar2.a0 = 0.0f;
                hibVar2.V();
                break;
        }
    }
}
