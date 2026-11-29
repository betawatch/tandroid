// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ud implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ie b;

    public /* synthetic */ ud(ie ieVar, byte b) {
        this.a = b;
        this.b = ieVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ie ieVar = this.b;
        switch (b) {
            case 0:
                ieVar.dismiss();
                break;
            case 1:
                if (!ieVar.isShowing()) {
                    try {
                        ieVar.show();
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 2:
                try {
                    ieVar.dismiss();
                    break;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 3:
                ieVar.dismiss();
                break;
            case 4:
                ieVar.dismiss();
                break;
            case 5:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                    ieVar.dismiss();
                    break;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            default:
                ieVar.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    v31 Q = d41.b0(S).Q(R.raw.error, 36, nd6.M0(2131748274, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
                break;
        }
    }
}
