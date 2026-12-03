// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uyc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ryc b;

    public /* synthetic */ uyc(ryc rycVar, byte b) {
        this.a = b;
        this.b = rycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ryc rycVar = this.b;
        switch (b) {
            case 0:
                rycVar.animate().rotation(0.0f).setDuration(120L).start();
                break;
            default:
                rycVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                break;
        }
    }
}
