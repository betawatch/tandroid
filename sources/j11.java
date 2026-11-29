// default package

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class j11 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ j11(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(aec.t0).cancelRequest(i, true);
                break;
            default:
                nd6 D0 = nd6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        kd6 kd6Var = (kd6) ((Map.Entry) it.next()).getValue();
                        if (kd6Var.c == i) {
                            ConnectionsManager.getInstance(kd6Var.d).cancelRequest(i, true);
                            it.remove();
                            kd6Var.a();
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
