// default package

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bt0 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bt0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((qj7) obj).run();
                break;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                break;
            case 2:
                bw1 bw1Var = (bw1) obj;
                bw1Var.v9 = true;
                bw1Var.t9 = 0;
                bw1Var.oc = 0;
                bw1Var.b5 = 0;
                bw1Var.P7();
                bw1Var.pc(false);
                break;
            case 3:
                ((w22) obj).D0();
                break;
            case 4:
                ((View) obj).setTag(null);
                break;
            case 5:
                ((o82) obj).d.D0();
                break;
            case 6:
                ua2 ua2Var = (ua2) obj;
                ua2Var.N0 = false;
                ua2Var.b = null;
                ua2Var.O0 = false;
                break;
            case 7:
                ((cc2) obj).n = null;
                break;
            case 8:
                wq2 wq2Var = (wq2) obj;
                ConnectionsManager.getInstance(wq2Var.d).cancelRequest(wq2Var.r, true);
                wq2Var.q = null;
                wq2Var.r = 0;
                break;
            case 9:
                ((a63) obj).J = false;
                break;
            case 10:
                ((r75) obj).c("AUTH_CANCELED");
                break;
            case 11:
                ((na6) obj).b();
                break;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                break;
            case 13:
                ((ss6) obj).f = true;
                break;
            default:
                ((ixc) obj).run();
                break;
        }
    }
}
