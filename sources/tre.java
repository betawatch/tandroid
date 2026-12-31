// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tre extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ vre c;

    public /* synthetic */ tre(vre vreVar, int i, byte b) {
        this.a = b;
        this.c = vreVar;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        vre vreVar = this.c;
        switch (b) {
            case 0:
                vreVar.r = 0;
                vreVar.setBackgroundColor(i);
                vreVar.invalidate();
                break;
            default:
                vreVar.setBackgroundColor(i);
                vreVar.r = 0;
                vreVar.invalidate();
                break;
        }
    }
}
