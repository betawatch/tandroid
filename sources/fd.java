// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ de b;

    public /* synthetic */ fd(de deVar, byte b) {
        this.a = b;
        this.b = deVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        de deVar = this.b;
        switch (b) {
            case 0:
                deVar.dismiss();
                break;
            case 1:
                if (!deVar.isShowing()) {
                    try {
                        deVar.show();
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 2:
                int i = de.k1;
                deVar.c();
                break;
            case 3:
                try {
                    deVar.dismiss();
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 4:
                deVar.dismiss();
                break;
            case 5:
                deVar.dismiss();
                break;
            case 6:
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                try {
                    deVar.dismiss();
                    break;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            default:
                deVar.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    b41 Q = j41.b0(T).Q(R.raw.error, 36, wi6.M0(2131748221, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
                break;
        }
    }
}
