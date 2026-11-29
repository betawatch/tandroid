// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tvc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qvc b;

    public /* synthetic */ tvc(qvc qvcVar, byte b) {
        this.a = b;
        this.b = qvcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qvc qvcVar = this.b;
        switch (b) {
            case 0:
                qvcVar.animate().rotation(0.0f).setDuration(120L).start();
                break;
            default:
                qvcVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                break;
        }
    }
}
