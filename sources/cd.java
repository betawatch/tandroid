// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qd b;

    public /* synthetic */ cd(qd qdVar, byte b) {
        this.a = b;
        this.b = qdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qd qdVar = this.b;
        switch (b) {
            case 0:
                qdVar.dismiss();
                break;
            case 1:
                if (!qdVar.isShowing()) {
                    try {
                        qdVar.show();
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 2:
                try {
                    qdVar.dismiss();
                    break;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 3:
                qdVar.dismiss();
                break;
            case 4:
                qdVar.dismiss();
                break;
            case 5:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                    qdVar.dismiss();
                    break;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
            default:
                qdVar.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    u31 Q = c41.b0(S).Q(R.raw.error, 36, ag6.M0(2131748295, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
                break;
        }
    }
}
