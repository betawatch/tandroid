// default package

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class i21 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ i21(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(ztc.w0).cancelRequest(i, true);
                break;
            default:
                on6 D0 = on6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        kn6 kn6Var = (kn6) ((Map.Entry) it.next()).getValue();
                        if (kn6Var.c == i) {
                            ConnectionsManager.getInstance(kn6Var.d).cancelRequest(i, true);
                            it.remove();
                            kn6Var.a();
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
