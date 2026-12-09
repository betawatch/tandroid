// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class s8a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u8a b;

    public /* synthetic */ s8a(u8a u8aVar, byte b) {
        this.a = b;
        this.b = u8aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        u8a u8aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                u8aVar.J = null;
                break;
            case 1:
                super.onAnimationEnd(animator);
                u8aVar.J = null;
                break;
            default:
                super.onAnimationEnd(animator);
                u8aVar.O = 0.0f;
                u8aVar.J = null;
                u8aVar.N = false;
                u8aVar.d(true, false);
                break;
        }
    }
}
