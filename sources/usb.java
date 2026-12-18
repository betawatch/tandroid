// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class usb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qtb b;

    public /* synthetic */ usb(qtb qtbVar, byte b) {
        this.a = b;
        this.b = qtbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qtb qtbVar = this.b;
        switch (b) {
            case 0:
                qtbVar.g1.m();
                break;
            default:
                qtbVar.n0();
                break;
        }
    }
}
