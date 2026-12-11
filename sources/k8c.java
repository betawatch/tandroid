// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class k8c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s8c b;

    public /* synthetic */ k8c(s8c s8cVar, byte b) {
        this.a = b;
        this.b = s8cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s8c s8cVar = this.b;
        switch (b) {
            case 0:
                if (s8cVar.b0 == animator) {
                    s8cVar.b0 = null;
                    break;
                }
                break;
            case 1:
                if (s8cVar.k0 == animator) {
                    s8cVar.k0 = null;
                }
                s8cVar.b(1.0f);
                break;
            default:
                if (s8cVar.K == animator) {
                    s8cVar.K = null;
                    break;
                }
                break;
        }
    }
}
