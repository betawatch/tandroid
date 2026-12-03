// default package

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
                ((fj7) obj).run();
                break;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                break;
            case 2:
                cw1 cw1Var = (cw1) obj;
                cw1Var.v9 = true;
                cw1Var.t9 = 0;
                cw1Var.jc = 0;
                cw1Var.b5 = 0;
                cw1Var.P7();
                cw1Var.oc(false);
                break;
            case 3:
                ((x22) obj).D0();
                break;
            case 4:
                ((View) obj).setTag(null);
                break;
            case 5:
                ((p82) obj).d.D0();
                break;
            case 6:
                va2 va2Var = (va2) obj;
                va2Var.N0 = false;
                va2Var.b = null;
                va2Var.O0 = false;
                break;
            case 7:
                ((dc2) obj).n = null;
                break;
            case 8:
                wq2 wq2Var = (wq2) obj;
                ConnectionsManager.getInstance(wq2Var.d).cancelRequest(wq2Var.r, true);
                wq2Var.q = null;
                wq2Var.r = 0;
                break;
            case 9:
                ((b63) obj).J = false;
                break;
            case 10:
                ((j75) obj).c("AUTH_CANCELED");
                break;
            case 11:
                ((da6) obj).b();
                break;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                break;
            case 13:
                ((is6) obj).f = true;
                break;
            default:
                ((qzc) obj).run();
                break;
        }
    }
}
