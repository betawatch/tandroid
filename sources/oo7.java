// default package

import android.app.Activity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ ef c;

    public /* synthetic */ oo7(Activity activity, ef efVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = efVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ef efVar = this.c;
        Activity activity = this.b;
        switch (b) {
            case 0:
                if (!activity.isFinishing()) {
                    try {
                        efVar.dismiss();
                        break;
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    if (!activity.isFinishing()) {
                        efVar.dismiss();
                        break;
                    }
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
                break;
        }
    }
}
