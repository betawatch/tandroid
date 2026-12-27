// default package

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tu0 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tu0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ps7) obj).run();
                break;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                break;
            case 2:
                rx1 rx1Var = (rx1) obj;
                rx1Var.C9 = true;
                rx1Var.A9 = 0;
                rx1Var.Ac = 0;
                rx1Var.g5 = 0;
                rx1Var.Y7();
                rx1Var.Ec(false);
                break;
            case 3:
                ((t42) obj).D0();
                break;
            case 4:
                ((View) obj).setTag(null);
                break;
            case 5:
                ((oa2) obj).d.D0();
                break;
            case 6:
                cd2 cd2Var = (cd2) obj;
                cd2Var.R0 = false;
                cd2Var.b = null;
                cd2Var.S0 = false;
                break;
            case 7:
                ((le2) obj).n = null;
                break;
            case 8:
                qt2 qt2Var = (qt2) obj;
                ConnectionsManager.getInstance(qt2Var.d).cancelRequest(qt2Var.r, true);
                qt2Var.q = null;
                qt2Var.r = 0;
                break;
            case 9:
                ((u83) obj).M = false;
                break;
            case 10:
                ((mf5) obj).c("AUTH_CANCELED");
                break;
            case 11:
                ((ej6) obj).b();
                break;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                break;
            case 13:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                ((AtomicBoolean) obj).set(true);
                break;
            case 14:
                p17 p17Var = (p17) obj;
                p17Var.f = true;
                p17Var.x.set(true);
                break;
            default:
                ((lse) obj).run();
                break;
        }
    }
}
