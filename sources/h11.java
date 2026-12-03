// default package

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class h11 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ h11(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(xgc.t0).cancelRequest(i, true);
                break;
            default:
                of6 D0 = of6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        kf6 kf6Var = (kf6) ((Map.Entry) it.next()).getValue();
                        if (kf6Var.c == i) {
                            ConnectionsManager.getInstance(kf6Var.d).cancelRequest(i, true);
                            it.remove();
                            kf6Var.a();
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
