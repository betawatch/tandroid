// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class k5c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s5c b;

    public /* synthetic */ k5c(s5c s5cVar, byte b) {
        this.a = b;
        this.b = s5cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s5c s5cVar = this.b;
        switch (b) {
            case 0:
                if (s5cVar.b0 == animator) {
                    s5cVar.b0 = null;
                    break;
                }
                break;
            case 1:
                if (s5cVar.k0 == animator) {
                    s5cVar.k0 = null;
                }
                s5cVar.b(1.0f);
                break;
            default:
                if (s5cVar.K == animator) {
                    s5cVar.K = null;
                    break;
                }
                break;
        }
    }
}
