// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class rdb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ neb b;

    public /* synthetic */ rdb(neb nebVar, byte b) {
        this.a = b;
        this.b = nebVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        neb nebVar = this.b;
        switch (b) {
            case 0:
                nebVar.g1.m();
                break;
            default:
                nebVar.n0();
                break;
        }
    }
}
