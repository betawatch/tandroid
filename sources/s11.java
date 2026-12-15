// default package

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                ConnectionsManager.getInstance(glc.t0).cancelRequest(i, true);
                break;
            default:
                ii6 D0 = ii6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        ei6 ei6Var = (ei6) ((Map.Entry) it.next()).getValue();
                        if (ei6Var.c == i) {
                            ConnectionsManager.getInstance(ei6Var.d).cancelRequest(i, true);
                            it.remove();
                            ei6Var.a();
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
