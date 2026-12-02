// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class v3d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w3d b;

    public /* synthetic */ v3d(w3d w3dVar, byte b) {
        this.a = b;
        this.b = w3dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w3d w3dVar = this.b;
        switch (b) {
            case 0:
                w3dVar.E = null;
                break;
            default:
                w3dVar.E = null;
                break;
        }
    }
}
