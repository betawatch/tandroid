// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class u3d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v3d b;

    public /* synthetic */ u3d(v3d v3dVar, byte b) {
        this.a = b;
        this.b = v3dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v3d v3dVar = this.b;
        switch (b) {
            case 0:
                v3dVar.E = null;
                break;
            default:
                v3dVar.E = null;
                break;
        }
    }
}
