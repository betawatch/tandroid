// default package

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                ((sl7) obj).run();
                break;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                break;
            case 2:
                gw1 gw1Var = (gw1) obj;
                gw1Var.v9 = true;
                gw1Var.t9 = 0;
                gw1Var.rc = 0;
                gw1Var.b5 = 0;
                gw1Var.M7();
                gw1Var.oc(false);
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
                fb2 fb2Var = (fb2) obj;
                fb2Var.N0 = false;
                fb2Var.b = null;
                fb2Var.O0 = false;
                break;
            case 7:
                ((pc2) obj).n = null;
                break;
            case 8:
                qr2 qr2Var = (qr2) obj;
                ConnectionsManager.getInstance(qr2Var.d).cancelRequest(qr2Var.r, true);
                qr2Var.q = null;
                qr2Var.r = 0;
                break;
            case 9:
                ((w63) obj).J = false;
                break;
            case 10:
                ((x95) obj).c("AUTH_CANCELED");
                break;
            case 11:
                ((xc6) obj).b();
                break;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                break;
            case 13:
                ((ru6) obj).f = true;
                break;
            default:
                ((kwc) obj).run();
                break;
        }
    }
}
