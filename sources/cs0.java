// default package

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cs0 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cs0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ig7) obj).run();
                break;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                break;
            case 2:
                cv1 cv1Var = (cv1) obj;
                cv1Var.u9 = true;
                cv1Var.s9 = 0;
                cv1Var.gc = 0;
                cv1Var.b5 = 0;
                cv1Var.P7();
                cv1Var.oc(false);
                break;
            case 3:
                s12 s12Var = (s12) obj;
                hsa hsaVar = s12Var.m4;
                if (hsaVar != null) {
                    hsaVar.d();
                }
                hsa hsaVar2 = new hsa((Object) s12Var.b, (rl4) hsa.p, 0.0f);
                s12Var.m4 = hsaVar2;
                hsaVar2.m.a(1.5f);
                s12Var.m4.m.b(1500.0f);
                s12Var.m4.h();
                break;
            case 4:
                ((View) obj).setTag(null);
                break;
            case 5:
                m92 m92Var = (m92) obj;
                m92Var.N0 = false;
                m92Var.b = null;
                m92Var.O0 = false;
                break;
            case 6:
                ((ua2) obj).n = null;
                break;
            case 7:
                op2 op2Var = (op2) obj;
                ConnectionsManager.getInstance(op2Var.d).cancelRequest(op2Var.r, true);
                op2Var.q = null;
                op2Var.r = 0;
                break;
            case 8:
                ((k43) obj).J = false;
                break;
            case 9:
                ((m45) obj).c("AUTH_CANCELED");
                break;
            case 10:
                ((h76) obj).b();
                break;
            case 11:
                ((CancellationTokenSource) obj).cancel();
                break;
            case 12:
                ((np6) obj).f = true;
                break;
            default:
                ((ryc) obj).run();
                break;
        }
    }
}
