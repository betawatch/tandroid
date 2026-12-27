// default package

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c31 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ c31(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(aee.w0).cancelRequest(i, true);
                break;
            default:
                oo6 D0 = oo6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        ko6 ko6Var = (ko6) ((Map.Entry) it.next()).getValue();
                        if (ko6Var.c == i) {
                            ConnectionsManager.getInstance(ko6Var.d).cancelRequest(i, true);
                            it.remove();
                            ko6Var.a();
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
