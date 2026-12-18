// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ee b;

    public /* synthetic */ fd(ee eeVar, byte b) {
        this.a = b;
        this.b = eeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ee eeVar = this.b;
        switch (b) {
            case 0:
                eeVar.dismiss();
                break;
            case 1:
                if (!eeVar.isShowing()) {
                    try {
                        eeVar.show();
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 2:
                int i = ee.n1;
                eeVar.c();
                break;
            case 3:
                try {
                    eeVar.dismiss();
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 4:
                eeVar.dismiss();
                break;
            case 5:
                eeVar.dismiss();
                break;
            case 6:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    eeVar.dismiss();
                    break;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            default:
                eeVar.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    w41 Q = d51.b0(S).Q(R.raw.error, 36, on6.M0(2131748234, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
                break;
        }
    }
}
