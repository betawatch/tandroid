// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class u6f extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b7f b;

    public /* synthetic */ u6f(b7f b7fVar, byte b) {
        this.a = b;
        this.b = b7fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b7f b7fVar = this.b;
        switch (b) {
            case 0:
                if (b7fVar.e0 == animator) {
                    b7fVar.e0 = null;
                    break;
                }
                break;
            case 1:
                if (b7fVar.n0 == animator) {
                    b7fVar.n0 = null;
                }
                b7fVar.b(1.0f);
                break;
            default:
                if (b7fVar.N == animator) {
                    b7fVar.N = null;
                    break;
                }
                break;
        }
    }
}
