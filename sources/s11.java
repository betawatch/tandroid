// default package

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                ConnectionsManager.getInstance(wkc.t0).cancelRequest(i, true);
                break;
            default:
                fi6 D0 = fi6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        bi6 bi6Var = (bi6) ((Map.Entry) it.next()).getValue();
                        if (bi6Var.c == i) {
                            ConnectionsManager.getInstance(bi6Var.d).cancelRequest(i, true);
                            it.remove();
                            bi6Var.a();
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
