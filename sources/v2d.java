// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v2d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s2d b;

    public /* synthetic */ v2d(s2d s2dVar, byte b) {
        this.a = b;
        this.b = s2dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s2d s2dVar = this.b;
        switch (b) {
            case 0:
                s2dVar.animate().rotation(0.0f).setDuration(120L).start();
                break;
            default:
                s2dVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                break;
        }
    }
}
