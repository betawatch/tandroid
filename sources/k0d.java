// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k0d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h0d b;

    public /* synthetic */ k0d(h0d h0dVar, byte b) {
        this.a = b;
        this.b = h0dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h0d h0dVar = this.b;
        switch (b) {
            case 0:
                h0dVar.animate().rotation(0.0f).setDuration(120L).start();
                break;
            default:
                h0dVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                break;
        }
    }
}
