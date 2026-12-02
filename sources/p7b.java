// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class p7b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q7b b;

    public /* synthetic */ p7b(q7b q7bVar, byte b) {
        this.a = b;
        this.b = q7bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q7b q7bVar = this.b;
        switch (b) {
            case 0:
                q7bVar.E = 1.0f;
                q7bVar.invalidate();
                q7bVar.H = null;
                break;
            case 1:
                q7bVar.m(((Float) q7bVar.w.getAnimatedValue()).floatValue());
                q7bVar.w = null;
                break;
            default:
                super.onAnimationEnd(animator);
                q7bVar.G = null;
                break;
        }
    }
}
