// default package

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class gt0 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gt0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((wj7) obj).run();
                break;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                break;
            case 2:
                gw1 gw1Var = (gw1) obj;
                gw1Var.v9 = true;
                gw1Var.t9 = 0;
                gw1Var.oc = 0;
                gw1Var.b5 = 0;
                gw1Var.P7();
                gw1Var.qc(false);
                break;
            case 3:
                ((b32) obj).D0();
                break;
            case 4:
                ((View) obj).setTag(null);
                break;
            case 5:
                ((t82) obj).d.D0();
                break;
            case 6:
                za2 za2Var = (za2) obj;
                za2Var.N0 = false;
                za2Var.b = null;
                za2Var.O0 = false;
                break;
            case 7:
                ((hc2) obj).n = null;
                break;
            case 8:
                ar2 ar2Var = (ar2) obj;
                ConnectionsManager.getInstance(ar2Var.d).cancelRequest(ar2Var.r, true);
                ar2Var.q = null;
                ar2Var.r = 0;
                break;
            case 9:
                ((e63) obj).J = false;
                break;
            case 10:
                ((x75) obj).c("AUTH_CANCELED");
                break;
            case 11:
                ((sa6) obj).b();
                break;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                break;
            case 13:
                ((ys6) obj).f = true;
                break;
            default:
                ((pxc) obj).run();
                break;
        }
    }
}
