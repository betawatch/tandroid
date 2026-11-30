// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ id b;

    public /* synthetic */ uc(id idVar, byte b) {
        this.a = b;
        this.b = idVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        id idVar = this.b;
        switch (b) {
            case 0:
                idVar.dismiss();
                break;
            case 1:
                if (!idVar.isShowing()) {
                    try {
                        idVar.show();
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 2:
                try {
                    idVar.dismiss();
                    break;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 3:
                idVar.dismiss();
                break;
            case 4:
                idVar.dismiss();
                break;
            case 5:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                    idVar.dismiss();
                    break;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
            default:
                idVar.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    w21 Q = e31.b0(S).Q(R.raw.error, 36, xd6.M0(2131748298, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
                break;
        }
    }
}
