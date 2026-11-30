// default package

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                ((lh7) obj).run();
                break;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                break;
            case 2:
                cv1 cv1Var = (cv1) obj;
                cv1Var.v9 = true;
                cv1Var.t9 = 0;
                cv1Var.jc = 0;
                cv1Var.b5 = 0;
                cv1Var.O7();
                cv1Var.oc(false);
                break;
            case 3:
                s12 s12Var = (s12) obj;
                pta ptaVar = s12Var.m4;
                if (ptaVar != null) {
                    ptaVar.d();
                }
                pta ptaVar2 = new pta((Object) s12Var.b, (wl4) pta.p, 0.0f);
                s12Var.m4 = ptaVar2;
                ptaVar2.m.a(1.5f);
                s12Var.m4.m.b(1500.0f);
                s12Var.m4.h();
                break;
            case 4:
                ((View) obj).setTag(null);
                break;
            case 5:
                n92 n92Var = (n92) obj;
                n92Var.N0 = false;
                n92Var.b = null;
                n92Var.O0 = false;
                break;
            case 6:
                ((va2) obj).n = null;
                break;
            case 7:
                pp2 pp2Var = (pp2) obj;
                ConnectionsManager.getInstance(pp2Var.d).cancelRequest(pp2Var.r, true);
                pp2Var.q = null;
                pp2Var.r = 0;
                break;
            case 8:
                ((m43) obj).J = false;
                break;
            case 9:
                ((q55) obj).c("AUTH_CANCELED");
                break;
            case 10:
                ((k86) obj).b();
                break;
            case 11:
                ((CancellationTokenSource) obj).cancel();
                break;
            case 12:
                ((qq6) obj).f = true;
                break;
            default:
                ((uyc) obj).run();
                break;
        }
    }
}
