// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dmb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gmb b;

    public /* synthetic */ dmb(gmb gmbVar, byte b) {
        this.a = b;
        this.b = gmbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gmb gmbVar = this.b;
        switch (b) {
            case 0:
                smb smbVar = gmbVar.j0;
                smbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                smbVar.V();
                break;
            default:
                smb smbVar2 = gmbVar.j0;
                smbVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                smbVar2.V();
                break;
        }
    }
}
