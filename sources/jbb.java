// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jbb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kbb b;

    public /* synthetic */ jbb(kbb kbbVar, byte b) {
        this.a = b;
        this.b = kbbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kbb kbbVar = this.b;
        switch (b) {
            case 0:
                kbbVar.s.setVisibility(8);
                break;
            case 1:
                kbbVar.s.setVisibility(8);
                break;
            default:
                kbbVar.s.setVisibility(8);
                break;
        }
    }
}
