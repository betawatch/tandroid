// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class v3f extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w3f b;

    public /* synthetic */ v3f(w3f w3fVar, byte b) {
        this.a = b;
        this.b = w3fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w3f w3fVar = this.b;
        switch (b) {
            case 0:
                w3fVar.b.s.setVisibility(8);
                break;
            default:
                w3fVar.b.a.setVisibility(8);
                break;
        }
    }
}
