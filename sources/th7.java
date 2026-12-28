// default package

import android.app.Activity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class th7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ ze c;

    public /* synthetic */ th7(Activity activity, ze zeVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = zeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ze zeVar = this.c;
        Activity activity = this.b;
        switch (b) {
            case 0:
                if (!activity.isFinishing()) {
                    try {
                        zeVar.dismiss();
                        break;
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    if (!activity.isFinishing()) {
                        zeVar.dismiss();
                        break;
                    }
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
                break;
        }
    }
}
