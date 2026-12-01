// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
                    zd4.g(e, true);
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
                    zd4.g(e2, true);
                    return;
                }
            default:
                hdVar.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    h31 Q = p31.b0(S).Q(R.raw.error, 36, ue6.M0(2131748298, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
                break;
        }
    }
}
