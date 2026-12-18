// default package

import android.app.Activity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ ee c;

    public /* synthetic */ pn7(Activity activity, ee eeVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = eeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ee eeVar = this.c;
        Activity activity = this.b;
        switch (b) {
            case 0:
                if (!activity.isFinishing()) {
                    try {
                        eeVar.dismiss();
                        break;
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    if (!activity.isFinishing()) {
                        eeVar.dismiss();
                        break;
                    }
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
                break;
        }
    }
}
