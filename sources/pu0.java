// default package

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pu0 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pu0(Object obj, int i, byte b) {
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
                ConnectionsManager.getInstance(((tu0) obj).a).cancelRequest(i, true);
                break;
            case 1:
                ((ig1) obj).i0(i);
                break;
            case 2:
                ((qv1) obj).a.getConnectionsManager().cancelRequest(i, true);
                break;
            case 3:
                int i2 = ChatActivityEnterView.U7;
                ((ChatActivityEnterView) obj).E3.getConnectionsManager().cancelRequest(i, true);
                break;
            case 4:
                fb2 fb2Var = (fb2) obj;
                fb2Var.O0 = false;
                fb2Var.b = null;
                fb2Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 5:
                ConnectionsManager.getInstance(((p44) ((m44) obj).c.b).G.d1).cancelRequest(i, true);
                break;
            case 6:
                ConnectionsManager.getInstance(((xf5) obj).j1.a).cancelRequest(i, true);
                break;
            case 7:
                ((qj6) obj).getConnectionsManager().cancelRequest(i, true);
                break;
            case 8:
                ((v6a) obj).getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                ((j1c) obj).e0(i);
                break;
        }
    }
}
