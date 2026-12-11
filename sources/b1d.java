// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class b1d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y0d b;

    public /* synthetic */ b1d(y0d y0dVar, byte b) {
        this.a = b;
        this.b = y0dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y0d y0dVar = this.b;
        switch (b) {
            case 0:
                y0dVar.animate().rotation(0.0f).setDuration(120L).start();
                break;
            default:
                y0dVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                break;
        }
    }
}
