// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
