// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class jjb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gkb b;

    public /* synthetic */ jjb(gkb gkbVar, byte b) {
        this.a = b;
        this.b = gkbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gkb gkbVar = this.b;
        switch (b) {
            case 0:
                gkbVar.d1.m();
                break;
            default:
                gkbVar.n0();
                break;
        }
    }
}
