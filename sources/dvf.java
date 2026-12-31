// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dvf extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ evf b;

    public /* synthetic */ dvf(evf evfVar, byte b) {
        this.a = b;
        this.b = evfVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        evf evfVar = this.b;
        switch (b) {
            case 0:
                evfVar.b.setVisibility(8);
                break;
            default:
                evfVar.c.setVisibility(8);
                break;
        }
    }
}
