// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lad extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nad b;

    public /* synthetic */ lad(nad nadVar, byte b) {
        this.a = b;
        this.b = nadVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nad nadVar = this.b;
        switch (b) {
            case 0:
                nadVar.r = 0;
                nadVar.invalidate();
                break;
            default:
                nadVar.s = 0;
                nadVar.invalidate();
                break;
        }
    }
}
