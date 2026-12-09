// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class itb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ktb c;

    public /* synthetic */ itb(ktb ktbVar, int i, byte b) {
        this.a = b;
        this.c = ktbVar;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        ktb ktbVar = this.c;
        switch (b) {
            case 0:
                ktbVar.r = 0;
                ktbVar.setBackgroundColor(i);
                ktbVar.invalidate();
                break;
            default:
                ktbVar.setBackgroundColor(i);
                ktbVar.r = 0;
                ktbVar.invalidate();
                break;
        }
    }
}
