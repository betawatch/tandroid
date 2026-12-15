// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class cvb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ evb c;

    public /* synthetic */ cvb(evb evbVar, int i, byte b) {
        this.a = b;
        this.c = evbVar;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        evb evbVar = this.c;
        switch (b) {
            case 0:
                evbVar.r = 0;
                evbVar.setBackgroundColor(i);
                evbVar.invalidate();
                break;
            default:
                evbVar.setBackgroundColor(i);
                evbVar.r = 0;
                evbVar.invalidate();
                break;
        }
    }
}
