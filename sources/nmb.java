// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nmb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ omb b;

    public /* synthetic */ nmb(omb ombVar, byte b) {
        this.a = b;
        this.b = ombVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        omb ombVar = this.b;
        switch (b) {
            case 0:
                ombVar.s.setVisibility(8);
                break;
            case 1:
                ombVar.s.setVisibility(8);
                break;
            default:
                ombVar.s.setVisibility(8);
                break;
        }
    }
}
