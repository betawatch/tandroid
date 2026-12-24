// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o6d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l6d b;

    public /* synthetic */ o6d(l6d l6dVar, byte b) {
        this.a = b;
        this.b = l6dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l6d l6dVar = this.b;
        switch (b) {
            case 0:
                l6dVar.animate().rotation(0.0f).setDuration(120L).start();
                break;
            default:
                l6dVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                break;
        }
    }
}
