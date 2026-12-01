// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hd b;

    public /* synthetic */ tc(hd hdVar, byte b) {
        this.a = b;
        this.b = hdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hd hdVar = this.b;
        switch (b) {
            case 0:
                hdVar.dismiss();
                break;
            case 1:
                if (!hdVar.isShowing()) {
                    try {
                        hdVar.show();
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 2:
                try {
                    hdVar.dismiss();
                    break;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 3:
                hdVar.dismiss();
                break;
            case 4:
                hdVar.dismiss();
                break;
            case 5:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                    hdVar.dismiss();
                    break;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
            default:
                hdVar.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    h31 Q = p31.b0(S).Q(R.raw.error, 36, ve6.M0(2131748298, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
                break;
        }
    }
}
