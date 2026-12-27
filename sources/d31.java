// default package

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d31 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ d31(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(mfe.w0).cancelRequest(i, true);
                break;
            default:
                qo6 D0 = qo6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        mo6 mo6Var = (mo6) ((Map.Entry) it.next()).getValue();
                        if (mo6Var.c == i) {
                            ConnectionsManager.getInstance(mo6Var.d).cancelRequest(i, true);
                            it.remove();
                            mo6Var.a();
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
