// default package

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                ((bs7) obj).run();
                break;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                break;
            case 2:
                qx1 qx1Var = (qx1) obj;
                qx1Var.C9 = true;
                qx1Var.A9 = 0;
                qx1Var.Ac = 0;
                qx1Var.g5 = 0;
                qx1Var.Y7();
                qx1Var.Ec(false);
                break;
            case 3:
                ((s42) obj).D0();
                break;
            case 4:
                ((View) obj).setTag(null);
                break;
            case 5:
                ((na2) obj).d.D0();
                break;
            case 6:
                bd2 bd2Var = (bd2) obj;
                bd2Var.R0 = false;
                bd2Var.b = null;
                bd2Var.S0 = false;
                break;
            case 7:
                ((ke2) obj).n = null;
                break;
            case 8:
                pt2 pt2Var = (pt2) obj;
                ConnectionsManager.getInstance(pt2Var.d).cancelRequest(pt2Var.r, true);
                pt2Var.q = null;
                pt2Var.r = 0;
                break;
            case 9:
                ((t83) obj).M = false;
                break;
            case 10:
                ((kf5) obj).c("AUTH_CANCELED");
                break;
            case 11:
                ((cj6) obj).b();
                break;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                break;
            case 13:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                ((AtomicBoolean) obj).set(true);
                break;
            case 14:
                b17 b17Var = (b17) obj;
                b17Var.f = true;
                b17Var.x.set(true);
                break;
            default:
                ((pse) obj).run();
                break;
        }
    }
}
