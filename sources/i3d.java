// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i3d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f3d b;

    public /* synthetic */ i3d(f3d f3dVar, byte b) {
        this.a = b;
        this.b = f3dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f3d f3dVar = this.b;
        switch (b) {
            case 0:
                f3dVar.animate().rotation(0.0f).setDuration(120L).start();
                break;
            default:
                f3dVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                break;
        }
    }
}
