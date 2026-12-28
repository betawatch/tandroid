// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ce implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ze b;

    public /* synthetic */ ce(ze zeVar, byte b) {
        this.a = b;
        this.b = zeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ze zeVar = this.b;
        switch (b) {
            case 0:
                zeVar.dismiss();
                break;
            case 1:
                if (!zeVar.isShowing()) {
                    try {
                        zeVar.show();
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 2:
                int i = ze.n1;
                zeVar.c();
                break;
            case 3:
                try {
                    zeVar.dismiss();
                    break;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 4:
                zeVar.dismiss();
                break;
            case 5:
                zeVar.dismiss();
                break;
            case 6:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    zeVar.dismiss();
                    break;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
            default:
                zeVar.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    n41 Q = u41.b0(T).Q(R.raw.error, 36, ki6.M0(2131748191, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
                break;
        }
    }
}
