// default package

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j31 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ j31(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(hwc.w0).cancelRequest(i, true);
                break;
            default:
                xo6 D0 = xo6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        to6 to6Var = (to6) ((Map.Entry) it.next()).getValue();
                        if (to6Var.c == i) {
                            ConnectionsManager.getInstance(to6Var.d).cancelRequest(i, true);
                            it.remove();
                            to6Var.a();
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
