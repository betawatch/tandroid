// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kkb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nkb b;

    public /* synthetic */ kkb(nkb nkbVar, byte b) {
        this.a = b;
        this.b = nkbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nkb nkbVar = this.b;
        switch (b) {
            case 0:
                zkb zkbVar = nkbVar.i0;
                zkbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zkbVar.V();
                break;
            default:
                zkb zkbVar2 = nkbVar.i0;
                zkbVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zkbVar2.V();
                break;
        }
    }
}
