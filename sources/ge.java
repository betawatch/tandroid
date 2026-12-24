// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ge implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef b;

    public /* synthetic */ ge(ef efVar, byte b) {
        this.a = b;
        this.b = efVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ef efVar = this.b;
        switch (b) {
            case 0:
                efVar.dismiss();
                break;
            case 1:
                if (!efVar.isShowing()) {
                    try {
                        efVar.show();
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 2:
                int i = ef.n1;
                efVar.c();
                break;
            case 3:
                try {
                    efVar.dismiss();
                    break;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 4:
                efVar.dismiss();
                break;
            case 5:
                efVar.dismiss();
                break;
            case 6:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    efVar.dismiss();
                    break;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
            default:
                efVar.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    w51 Q = d61.b0(T).Q(R.raw.error, 36, xo6.M0(2131748188, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
                break;
        }
    }
}
