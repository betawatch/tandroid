// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jye extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rye b;

    public /* synthetic */ jye(rye ryeVar, byte b) {
        this.a = b;
        this.b = ryeVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rye ryeVar = this.b;
        switch (b) {
            case 0:
                if (ryeVar.e0 == animator) {
                    ryeVar.e0 = null;
                    break;
                }
                break;
            case 1:
                if (ryeVar.n0 == animator) {
                    ryeVar.n0 = null;
                }
                ryeVar.b(1.0f);
                break;
            default:
                if (ryeVar.N == animator) {
                    ryeVar.N = null;
                    break;
                }
                break;
        }
    }
}
