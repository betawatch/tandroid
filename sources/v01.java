// default package

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class v01 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ v01(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(dgc.t0).cancelRequest(i, true);
                break;
            default:
                ue6 D0 = ue6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        qe6 qe6Var = (qe6) ((Map.Entry) it.next()).getValue();
                        if (qe6Var.c == i) {
                            ConnectionsManager.getInstance(qe6Var.d).cancelRequest(i, true);
                            it.remove();
                            qe6Var.a();
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
