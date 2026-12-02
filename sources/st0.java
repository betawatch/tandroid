// default package

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class st0 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ st0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(((wt0) obj).a).cancelRequest(i, true);
                break;
            case 1:
                ((jf1) obj).h0(i);
                break;
            case 2:
                ((yu1) obj).a.getConnectionsManager().cancelRequest(i, true);
                break;
            case 3:
                int i2 = ChatActivityEnterView.X7;
                ((ChatActivityEnterView) obj).E3.getConnectionsManager().cancelRequest(i, true);
                break;
            case 4:
                ha2 ha2Var = (ha2) obj;
                ha2Var.O0 = false;
                ha2Var.b = null;
                ha2Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 5:
                ConnectionsManager.getInstance(((w24) ((t24) obj).c.b).G.d1).cancelRequest(i, true);
                break;
            case 6:
                ConnectionsManager.getInstance(((jc5) obj).j1.a).cancelRequest(i, true);
                break;
            case 7:
                ((ag6) obj).getConnectionsManager().cancelRequest(i, true);
                break;
            case 8:
                ((r2a) obj).getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                ((cwb) obj).d0(i);
                break;
        }
    }
}
