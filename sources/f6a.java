// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class f6a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h6a b;

    public /* synthetic */ f6a(h6a h6aVar, byte b) {
        this.a = b;
        this.b = h6aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        h6a h6aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                h6aVar.J = null;
                break;
            case 1:
                super.onAnimationEnd(animator);
                h6aVar.J = null;
                break;
            default:
                super.onAnimationEnd(animator);
                h6aVar.O = 0.0f;
                h6aVar.J = null;
                h6aVar.N = false;
                h6aVar.d(true, false);
                break;
        }
    }
}
