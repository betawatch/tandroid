// default package

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class n11 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ n11(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(uic.t0).cancelRequest(i, true);
                break;
            default:
                fg6 D0 = fg6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        bg6 bg6Var = (bg6) ((Map.Entry) it.next()).getValue();
                        if (bg6Var.c == i) {
                            ConnectionsManager.getInstance(bg6Var.d).cancelRequest(i, true);
                            it.remove();
                            bg6Var.a();
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
