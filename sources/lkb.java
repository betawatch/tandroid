// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class lkb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nkb b;

    public /* synthetic */ lkb(nkb nkbVar, byte b) {
        this.a = b;
        this.b = nkbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nkb nkbVar = this.b;
        switch (b) {
            case 0:
                zkb zkbVar = nkbVar.i0;
                zkbVar.Y = 0.0f;
                zkbVar.V();
                break;
            default:
                zkb zkbVar2 = nkbVar.i0;
                zkbVar2.X = 0.0f;
                zkbVar2.a0 = 0.0f;
                zkbVar2.V();
                break;
        }
    }
}
