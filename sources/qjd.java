// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qjd extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rjd b;

    public /* synthetic */ qjd(rjd rjdVar, byte b) {
        this.a = b;
        this.b = rjdVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rjd rjdVar = this.b;
        switch (b) {
            case 0:
                rjdVar.H = null;
                break;
            default:
                rjdVar.H = null;
                break;
        }
    }
}
