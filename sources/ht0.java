// default package

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                ((ce7) obj).run();
                break;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                break;
            case 2:
                ku1 ku1Var = (ku1) obj;
                ku1Var.C9 = true;
                ku1Var.A9 = 0;
                ku1Var.Ac = 0;
                ku1Var.g5 = 0;
                ku1Var.Y7();
                ku1Var.Gc(false);
                break;
            case 3:
                ((f12) obj).D0();
                break;
            case 4:
                ((View) obj).setTag(null);
                break;
            case 5:
                ((s62) obj).d.D0();
                break;
            case 6:
                b92 b92Var = (b92) obj;
                b92Var.R0 = false;
                b92Var.b = null;
                b92Var.S0 = false;
                break;
            case 7:
                ((ba2) obj).n = null;
                break;
            case 8:
                ro2 ro2Var = (ro2) obj;
                ConnectionsManager.getInstance(ro2Var.d).cancelRequest(ro2Var.r, true);
                ro2Var.q = null;
                ro2Var.r = 0;
                break;
            case 9:
                ((h33) obj).M = false;
                break;
            case 10:
                ((u65) obj).c("AUTH_CANCELED");
                break;
            case 11:
                ((m76) obj).b();
                break;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                break;
            case 13:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                ((AtomicBoolean) obj).set(true);
                break;
            case 14:
                sp6 sp6Var = (sp6) obj;
                sp6Var.f = true;
                sp6Var.x.set(true);
                break;
            default:
                ((i2g) obj).run();
                break;
        }
    }
}
