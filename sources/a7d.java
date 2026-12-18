// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class a7d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b7d b;

    public /* synthetic */ a7d(b7d b7dVar, byte b) {
        this.a = b;
        this.b = b7dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b7d b7dVar = this.b;
        switch (b) {
            case 0:
                b7dVar.b.setVisibility(8);
                break;
            default:
                b7dVar.c.setVisibility(8);
                break;
        }
    }
}
