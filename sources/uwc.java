// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uwc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rwc b;

    public /* synthetic */ uwc(rwc rwcVar, byte b) {
        this.a = b;
        this.b = rwcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rwc rwcVar = this.b;
        switch (b) {
            case 0:
                rwcVar.animate().rotation(0.0f).setDuration(120L).start();
                break;
            default:
                rwcVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                break;
        }
    }
}
