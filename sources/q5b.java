// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class q5b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r5b b;

    public /* synthetic */ q5b(r5b r5bVar, byte b) {
        this.a = b;
        this.b = r5bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r5b r5bVar = this.b;
        switch (b) {
            case 0:
                r5bVar.s.setVisibility(8);
                break;
            case 1:
                r5bVar.s.setVisibility(8);
                break;
            default:
                r5bVar.s.setVisibility(8);
                break;
        }
    }
}
