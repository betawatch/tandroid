// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
