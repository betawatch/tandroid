// default package

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class i11 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ i11(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(nic.t0).cancelRequest(i, true);
                break;
            default:
                ag6 D0 = ag6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        wf6 wf6Var = (wf6) ((Map.Entry) it.next()).getValue();
                        if (wf6Var.c == i) {
                            ConnectionsManager.getInstance(wf6Var.d).cancelRequest(i, true);
                            it.remove();
                            wf6Var.a();
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
