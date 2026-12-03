// default package

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class at0 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ at0(Object obj, byte b) {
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
                bw1 bw1Var = (bw1) obj;
                bw1Var.v9 = true;
                bw1Var.t9 = 0;
                bw1Var.jc = 0;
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
                vq2 vq2Var = (vq2) obj;
                ConnectionsManager.getInstance(vq2Var.d).cancelRequest(vq2Var.r, true);
                vq2Var.q = null;
                vq2Var.r = 0;
                break;
            case 9:
                ((a63) obj).J = false;
                break;
            case 10:
                ((i75) obj).c("AUTH_CANCELED");
                break;
            case 11:
                ((ca6) obj).b();
                break;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                break;
            case 13:
                ((hs6) obj).f = true;
                break;
            default:
                ((qzc) obj).run();
                break;
        }
    }
}
