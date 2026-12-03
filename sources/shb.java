// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class shb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uhb b;

    public /* synthetic */ shb(uhb uhbVar, byte b) {
        this.a = b;
        this.b = uhbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uhb uhbVar = this.b;
        switch (b) {
            case 0:
                gib gibVar = uhbVar.C0;
                gibVar.Y = 0.0f;
                gibVar.V();
                break;
            default:
                gib gibVar2 = uhbVar.C0;
                gibVar2.X = 0.0f;
                gibVar2.a0 = 0.0f;
                gibVar2.V();
                break;
        }
    }
}
