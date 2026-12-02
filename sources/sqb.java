// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class sqb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ uqb c;

    public /* synthetic */ sqb(uqb uqbVar, int i, byte b) {
        this.a = b;
        this.c = uqbVar;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        uqb uqbVar = this.c;
        switch (b) {
            case 0:
                uqbVar.r = 0;
                uqbVar.setBackgroundColor(i);
                uqbVar.invalidate();
                break;
            default:
                uqbVar.setBackgroundColor(i);
                uqbVar.r = 0;
                uqbVar.invalidate();
                break;
        }
    }
}
