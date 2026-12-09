// default package

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                ((cl7) obj).run();
                break;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                break;
            case 2:
                kw1 kw1Var = (kw1) obj;
                kw1Var.v9 = true;
                kw1Var.t9 = 0;
                kw1Var.oc = 0;
                kw1Var.b5 = 0;
                kw1Var.P7();
                kw1Var.qc(false);
                break;
            case 3:
                ((f32) obj).D0();
                break;
            case 4:
                ((View) obj).setTag(null);
                break;
            case 5:
                ((x82) obj).d.D0();
                break;
            case 6:
                eb2 eb2Var = (eb2) obj;
                eb2Var.N0 = false;
                eb2Var.b = null;
                eb2Var.O0 = false;
                break;
            case 7:
                ((mc2) obj).n = null;
                break;
            case 8:
                fr2 fr2Var = (fr2) obj;
                ConnectionsManager.getInstance(fr2Var.d).cancelRequest(fr2Var.r, true);
                fr2Var.q = null;
                fr2Var.r = 0;
                break;
            case 9:
                ((k63) obj).J = false;
                break;
            case 10:
                ((c95) obj).c("AUTH_CANCELED");
                break;
            case 11:
                ((xb6) obj).b();
                break;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                break;
            case 13:
                ((du6) obj).f = true;
                break;
            default:
                ((gwc) obj).run();
                break;
        }
    }
}
