// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g3d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d3d b;

    public /* synthetic */ g3d(d3d d3dVar, byte b) {
        this.a = b;
        this.b = d3dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d3d d3dVar = this.b;
        switch (b) {
            case 0:
                d3dVar.animate().rotation(0.0f).setDuration(120L).start();
                break;
            default:
                d3dVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                break;
        }
    }
}
