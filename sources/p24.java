// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class p24 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ s44 c;

    public /* synthetic */ p24(s44 s44Var, boolean z, byte b) {
        this.a = b;
        this.c = s44Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s44 s44Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    s44Var.y.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    s44Var.E.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
