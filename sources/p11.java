// default package

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class p11 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ p11(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(znc.t0).cancelRequest(i, true);
                break;
            default:
                wi6 D0 = wi6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        si6 si6Var = (si6) ((Map.Entry) it.next()).getValue();
                        if (si6Var.c == i) {
                            ConnectionsManager.getInstance(si6Var.d).cancelRequest(i, true);
                            it.remove();
                            si6Var.a();
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
