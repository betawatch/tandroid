// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class cmb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ emb b;

    public /* synthetic */ cmb(emb embVar, byte b) {
        this.a = b;
        this.b = embVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        emb embVar = this.b;
        switch (b) {
            case 0:
                qmb qmbVar = embVar.j0;
                qmbVar.Y = 0.0f;
                qmbVar.V();
                break;
            default:
                qmb qmbVar2 = embVar.j0;
                qmbVar2.X = 0.0f;
                qmbVar2.a0 = 0.0f;
                qmbVar2.V();
                break;
        }
    }
}
