// default package

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class k01 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ k01(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(pdc.t0).cancelRequest(i, true);
                break;
            default:
                sc6 D0 = sc6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        pc6 pc6Var = (pc6) ((Map.Entry) it.next()).getValue();
                        if (pc6Var.c == i) {
                            ConnectionsManager.getInstance(pc6Var.d).cancelRequest(i, true);
                            it.remove();
                            pc6Var.a();
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
