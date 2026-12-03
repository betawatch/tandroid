// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pd b;

    public /* synthetic */ bd(pd pdVar, byte b) {
        this.a = b;
        this.b = pdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pd pdVar = this.b;
        switch (b) {
            case 0:
                pdVar.dismiss();
                break;
            case 1:
                if (!pdVar.isShowing()) {
                    try {
                        pdVar.show();
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 2:
                try {
                    pdVar.dismiss();
                    break;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 3:
                pdVar.dismiss();
                break;
            case 4:
                pdVar.dismiss();
                break;
            case 5:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                    pdVar.dismiss();
                    break;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
            default:
                pdVar.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    t31 Q = b41.b0(S).Q(R.raw.error, 36, of6.M0(2131748295, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
                break;
        }
    }
}
