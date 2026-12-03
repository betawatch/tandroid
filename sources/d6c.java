// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class d6c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l6c b;

    public /* synthetic */ d6c(l6c l6cVar, byte b) {
        this.a = b;
        this.b = l6cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l6c l6cVar = this.b;
        switch (b) {
            case 0:
                if (l6cVar.b0 == animator) {
                    l6cVar.b0 = null;
                    break;
                }
                break;
            case 1:
                if (l6cVar.k0 == animator) {
                    l6cVar.k0 = null;
                }
                l6cVar.b(1.0f);
                break;
            default:
                if (l6cVar.K == animator) {
                    l6cVar.K = null;
                    break;
                }
                break;
        }
    }
}
