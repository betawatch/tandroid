// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class p5a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r5a b;

    public /* synthetic */ p5a(r5a r5aVar, byte b) {
        this.a = b;
        this.b = r5aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r5a r5aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                r5aVar.J = null;
                break;
            case 1:
                super.onAnimationEnd(animator);
                r5aVar.J = null;
                break;
            default:
                super.onAnimationEnd(animator);
                r5aVar.O = 0.0f;
                r5aVar.J = null;
                r5aVar.N = false;
                r5aVar.d(true, false);
                break;
        }
    }
}
