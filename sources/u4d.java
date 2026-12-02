// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class u4d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4d b;

    public /* synthetic */ u4d(v4d v4dVar, byte b) {
        this.a = b;
        this.b = v4dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v4d v4dVar = this.b;
        switch (b) {
            case 0:
                v4dVar.E = null;
                break;
            default:
                v4dVar.E = null;
                break;
        }
    }
}
