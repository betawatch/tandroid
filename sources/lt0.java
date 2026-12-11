// default package

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lt0 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lt0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((pk7) obj).run();
                break;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                break;
            case 2:
                hw1 hw1Var = (hw1) obj;
                hw1Var.v9 = true;
                hw1Var.t9 = 0;
                hw1Var.sc = 0;
                hw1Var.b5 = 0;
                hw1Var.Q7();
                hw1Var.rc(false);
                break;
            case 3:
                ((b32) obj).D0();
                break;
            case 4:
                ((View) obj).setTag(null);
                break;
            case 5:
                ((v82) obj).d.D0();
                break;
            case 6:
                cb2 cb2Var = (cb2) obj;
                cb2Var.N0 = false;
                cb2Var.b = null;
                cb2Var.O0 = false;
                break;
            case 7:
                ((kc2) obj).n = null;
                break;
            case 8:
                er2 er2Var = (er2) obj;
                ConnectionsManager.getInstance(er2Var.d).cancelRequest(er2Var.r, true);
                er2Var.q = null;
                er2Var.r = 0;
                break;
            case 9:
                ((i63) obj).J = false;
                break;
            case 10:
                ((b95) obj).c("AUTH_CANCELED");
                break;
            case 11:
                ((wb6) obj).b();
                break;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                break;
            case 13:
                ((rt6) obj).f = true;
                break;
            default:
                ((xvc) obj).run();
                break;
        }
    }
}
