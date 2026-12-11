// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class b7d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c7d b;

    public /* synthetic */ b7d(c7d c7dVar, byte b) {
        this.a = b;
        this.b = c7dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        c7d c7dVar = this.b;
        switch (b) {
            case 0:
                c7dVar.E = null;
                break;
            default:
                c7dVar.E = null;
                break;
        }
    }
}
