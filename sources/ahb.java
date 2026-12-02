// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class ahb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ chb b;

    public /* synthetic */ ahb(chb chbVar, byte b) {
        this.a = b;
        this.b = chbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        chb chbVar = this.b;
        switch (b) {
            case 0:
                ohb ohbVar = chbVar.y0;
                ohbVar.Y = 0.0f;
                ohbVar.V();
                break;
            default:
                ohb ohbVar2 = chbVar.y0;
                ohbVar2.X = 0.0f;
                ohbVar2.a0 = 0.0f;
                ohbVar2.V();
                break;
        }
    }
}
