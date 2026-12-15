// default package

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class s11 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ s11(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(dlc.t0).cancelRequest(i, true);
                break;
            default:
                hi6 D0 = hi6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        di6 di6Var = (di6) ((Map.Entry) it.next()).getValue();
                        if (di6Var.c == i) {
                            ConnectionsManager.getInstance(di6Var.d).cancelRequest(i, true);
                            it.remove();
                            di6Var.a();
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
