// default package

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                ConnectionsManager.getInstance(njc.t0).cancelRequest(i, true);
                break;
            default:
                kh6 D0 = kh6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        gh6 gh6Var = (gh6) ((Map.Entry) it.next()).getValue();
                        if (gh6Var.c == i) {
                            ConnectionsManager.getInstance(gh6Var.d).cancelRequest(i, true);
                            it.remove();
                            gh6Var.a();
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
