// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ee implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bf b;

    public /* synthetic */ ee(bf bfVar, byte b) {
        this.a = b;
        this.b = bfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bf bfVar = this.b;
        switch (b) {
            case 0:
                bfVar.dismiss();
                break;
            case 1:
                if (!bfVar.isShowing()) {
                    try {
                        bfVar.show();
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 2:
                int i = bf.n1;
                bfVar.c();
                break;
            case 3:
                try {
                    bfVar.dismiss();
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 4:
                bfVar.dismiss();
                break;
            case 5:
                bfVar.dismiss();
                break;
            case 6:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    bfVar.dismiss();
                    break;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
            default:
                bfVar.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    c41 Q = j41.b0(T).Q(R.raw.error, 36, rf6.M0(2131748158, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
                break;
        }
    }
}
