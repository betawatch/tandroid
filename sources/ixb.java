// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ixb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ kxb c;

    public /* synthetic */ ixb(kxb kxbVar, int i, byte b) {
        this.a = b;
        this.c = kxbVar;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        kxb kxbVar = this.c;
        switch (b) {
            case 0:
                kxbVar.r = 0;
                kxbVar.setBackgroundColor(i);
                kxbVar.invalidate();
                break;
            default:
                kxbVar.setBackgroundColor(i);
                kxbVar.r = 0;
                kxbVar.invalidate();
                break;
        }
    }
}
