// default package

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class os0 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ os0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((mi7) obj).run();
                break;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                break;
            case 2:
                ov1 ov1Var = (ov1) obj;
                ov1Var.v9 = true;
                ov1Var.t9 = 0;
                ov1Var.jc = 0;
                ov1Var.b5 = 0;
                ov1Var.O7();
                ov1Var.nc(false);
                break;
            case 3:
                ((j22) obj).D0();
                break;
            case 4:
                ((View) obj).setTag(null);
                break;
            case 5:
                ((b82) obj).d.D0();
                break;
            case 6:
                ha2 ha2Var = (ha2) obj;
                ha2Var.N0 = false;
                ha2Var.b = null;
                ha2Var.O0 = false;
                break;
            case 7:
                ((pb2) obj).n = null;
                break;
            case 8:
                iq2 iq2Var = (iq2) obj;
                ConnectionsManager.getInstance(iq2Var.d).cancelRequest(iq2Var.r, true);
                iq2Var.q = null;
                iq2Var.r = 0;
                break;
            case 9:
                ((h53) obj).J = false;
                break;
            case 10:
                ((o65) obj).c("AUTH_CANCELED");
                break;
            case 11:
                ((i96) obj).b();
                break;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                break;
            case 13:
                ((or6) obj).f = true;
                break;
            default:
                ((xzc) obj).run();
                break;
        }
    }
}
