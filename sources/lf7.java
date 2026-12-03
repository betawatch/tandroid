// default package

import android.app.Activity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ qd c;

    public /* synthetic */ lf7(Activity activity, qd qdVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = qdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qd qdVar = this.c;
        Activity activity = this.b;
        switch (b) {
            case 0:
                if (!activity.isFinishing()) {
                    try {
                        qdVar.dismiss();
                        break;
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    if (!activity.isFinishing()) {
                        qdVar.dismiss();
                        break;
                    }
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
                break;
        }
    }
}
