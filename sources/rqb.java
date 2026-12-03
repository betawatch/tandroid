// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rqb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ tqb c;

    public /* synthetic */ rqb(tqb tqbVar, int i, byte b) {
        this.a = b;
        this.c = tqbVar;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        tqb tqbVar = this.c;
        switch (b) {
            case 0:
                tqbVar.r = 0;
                tqbVar.setBackgroundColor(i);
                tqbVar.invalidate();
                break;
            default:
                tqbVar.setBackgroundColor(i);
                tqbVar.r = 0;
                tqbVar.invalidate();
                break;
        }
    }
}
