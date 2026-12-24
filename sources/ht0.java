// default package

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ht0 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ht0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((um7) obj).run();
                break;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                break;
            case 2:
                zv1 zv1Var = (zv1) obj;
                zv1Var.x9 = true;
                zv1Var.v9 = 0;
                zv1Var.uc = 0;
                zv1Var.c5 = 0;
                zv1Var.N7();
                zv1Var.rc(false);
                break;
            case 3:
                ((u22) obj).D0();
                break;
            case 4:
                ((View) obj).setTag(null);
                break;
            case 5:
                ((q82) obj).d.D0();
                break;
            case 6:
                eb2 eb2Var = (eb2) obj;
                eb2Var.O0 = false;
                eb2Var.b = null;
                eb2Var.P0 = false;
                break;
            case 7:
                ((oc2) obj).n = null;
                break;
            case 8:
                or2 or2Var = (or2) obj;
                ConnectionsManager.getInstance(or2Var.d).cancelRequest(or2Var.r, true);
                or2Var.q = null;
                or2Var.r = 0;
                break;
            case 9:
                ((r63) obj).J = false;
                break;
            case 10:
                ((da5) obj).c("AUTH_CANCELED");
                break;
            case 11:
                ((jd6) obj).b();
                break;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                break;
            case 13:
                ((sv6) obj).f = true;
                break;
            default:
                ((c5d) obj).run();
                break;
        }
    }
}
