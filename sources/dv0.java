// default package

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dv0 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dv0(Object obj, int i, byte b) {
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
                ConnectionsManager.getInstance(((hv0) obj).a).cancelRequest(i, true);
                break;
            case 1:
                ((ch1) obj).o0(i);
                break;
            case 2:
                ((jw1) obj).a.getConnectionsManager().cancelRequest(i, true);
                break;
            case 3:
                float f = ChatActivityEnterView.j9;
                ((ChatActivityEnterView) obj).H3.getConnectionsManager().cancelRequest(i, true);
                break;
            case 4:
                ic2 ic2Var = (ic2) obj;
                ic2Var.R0 = false;
                ic2Var.b = null;
                ic2Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 5:
                ConnectionsManager.getInstance(((i74) ((f74) obj).c.b).J.g1).cancelRequest(i, true);
                break;
            case 6:
                ConnectionsManager.getInstance(((rk5) obj).m1.a).cancelRequest(i, true);
                break;
            case 7:
                ((vo6) obj).getConnectionsManager().cancelRequest(i, true);
                break;
            case 8:
                ((lea) obj).getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                ((o9c) obj).k0(i);
                break;
        }
    }
}
