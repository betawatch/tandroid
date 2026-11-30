// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kvc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hvc b;

    public /* synthetic */ kvc(hvc hvcVar, byte b) {
        this.a = b;
        this.b = hvcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hvc hvcVar = this.b;
        switch (b) {
            case 0:
                hvcVar.animate().rotation(0.0f).setDuration(120L).start();
                break;
            default:
                hvcVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                break;
        }
    }
}
