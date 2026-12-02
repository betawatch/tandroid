// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class shb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vhb b;

    public /* synthetic */ shb(vhb vhbVar, byte b) {
        this.a = b;
        this.b = vhbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vhb vhbVar = this.b;
        switch (b) {
            case 0:
                hib hibVar = vhbVar.C0;
                hibVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hibVar.V();
                break;
            default:
                hib hibVar2 = vhbVar.C0;
                hibVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hibVar2.V();
                break;
        }
    }
}
