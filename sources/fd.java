// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                    cg4.g(e, true);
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
                    cg4.g(e2, true);
                    return;
                }
            default:
                deVar.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    e41 Q = m41.b0(S).Q(R.raw.error, 36, ii6.M0(2131748270, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
                break;
        }
    }
}
