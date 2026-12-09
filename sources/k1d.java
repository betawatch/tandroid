// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k1d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h1d b;

    public /* synthetic */ k1d(h1d h1dVar, byte b) {
        this.a = b;
        this.b = h1dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h1d h1dVar = this.b;
        switch (b) {
            case 0:
                h1dVar.animate().rotation(0.0f).setDuration(120L).start();
                break;
            default:
                h1dVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                break;
        }
    }
}
