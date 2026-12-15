// default package

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                ConnectionsManager.getInstance(ilc.t0).cancelRequest(i, true);
                break;
            default:
                ki6 D0 = ki6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        gi6 gi6Var = (gi6) ((Map.Entry) it.next()).getValue();
                        if (gi6Var.c == i) {
                            ConnectionsManager.getInstance(gi6Var.d).cancelRequest(i, true);
                            it.remove();
                            gi6Var.a();
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
