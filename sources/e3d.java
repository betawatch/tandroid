// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e3d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b3d b;

    public /* synthetic */ e3d(b3d b3dVar, byte b) {
        this.a = b;
        this.b = b3dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b3d b3dVar = this.b;
        switch (b) {
            case 0:
                b3dVar.animate().rotation(0.0f).setDuration(120L).start();
                break;
            default:
                b3dVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                break;
        }
    }
}
