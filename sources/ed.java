// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ed implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce b;

    public /* synthetic */ ed(ce ceVar, byte b) {
        this.a = b;
        this.b = ceVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ce ceVar = this.b;
        switch (b) {
            case 0:
                ceVar.dismiss();
                break;
            case 1:
                if (!ceVar.isShowing()) {
                    try {
                        ceVar.show();
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 2:
                int i = ce.k1;
                ceVar.c();
                break;
            case 3:
                try {
                    ceVar.dismiss();
                    break;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 4:
                ceVar.dismiss();
                break;
            case 5:
                ceVar.dismiss();
                break;
            case 6:
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                try {
                    ceVar.dismiss();
                    break;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
            default:
                ceVar.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    e41 Q = m41.b0(S).Q(R.raw.error, 36, jh6.M0(2131748279, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
                break;
        }
    }
}
