// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ge implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ df b;

    public /* synthetic */ ge(df dfVar, byte b) {
        this.a = b;
        this.b = dfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        df dfVar = this.b;
        switch (b) {
            case 0:
                dfVar.dismiss();
                break;
            case 1:
                if (!dfVar.isShowing()) {
                    try {
                        dfVar.show();
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 2:
                int i = df.n1;
                dfVar.c();
                break;
            case 3:
                try {
                    dfVar.dismiss();
                    break;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            case 4:
                dfVar.dismiss();
                break;
            case 5:
                dfVar.dismiss();
                break;
            case 6:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    dfVar.dismiss();
                    break;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    return;
                }
            default:
                dfVar.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    p51 Q = w51.b0(T).Q(R.raw.error, 36, oo6.M0(2131748191, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
                break;
        }
    }
}
