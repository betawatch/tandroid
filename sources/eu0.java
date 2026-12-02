// default package

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eu0 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ eu0(Object obj, int i, byte b) {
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
                ConnectionsManager.getInstance(((iu0) obj).a).cancelRequest(i, true);
                break;
            case 1:
                ((wf1) obj).h0(i);
                break;
            case 2:
                ((lv1) obj).a.getConnectionsManager().cancelRequest(i, true);
                break;
            case 3:
                int i2 = ChatActivityEnterView.Y7;
                ((ChatActivityEnterView) obj).E3.getConnectionsManager().cancelRequest(i, true);
                break;
            case 4:
                ua2 ua2Var = (ua2) obj;
                ua2Var.O0 = false;
                ua2Var.b = null;
                ua2Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 5:
                ConnectionsManager.getInstance(((r34) ((o34) obj).c.b).G.d1).cancelRequest(i, true);
                break;
            case 6:
                ConnectionsManager.getInstance(((ed5) obj).j1.a).cancelRequest(i, true);
                break;
            case 7:
                ((vg6) obj).getConnectionsManager().cancelRequest(i, true);
                break;
            case 8:
                ((h3a) obj).getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                ((vwb) obj).d0(i);
                break;
        }
    }
}
