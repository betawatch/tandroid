// default package

import android.app.Activity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bp7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ ef c;

    public /* synthetic */ bp7(Activity activity, ef efVar, byte b) {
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
                        tk4.g(e, true);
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
                    tk4.g(e2, true);
                    return;
                }
                break;
        }
    }
}
