// default package

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gt0 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gt0(Object obj, int i, byte b) {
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
                ConnectionsManager.getInstance(((kt0) obj).a).cancelRequest(i, true);
                break;
            case 1:
                ((xe1) obj).f0(i);
                break;
            case 2:
                ((mu1) obj).a.getConnectionsManager().cancelRequest(i, true);
                break;
            case 3:
                int i2 = ChatActivityEnterView.X7;
                ((ChatActivityEnterView) obj).E3.getConnectionsManager().cancelRequest(i, true);
                break;
            case 4:
                m92 m92Var = (m92) obj;
                m92Var.O0 = false;
                m92Var.b = null;
                m92Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 5:
                ConnectionsManager.getInstance(((x14) ((u14) obj).c.b).G.d1).cancelRequest(i, true);
                break;
            case 6:
                ConnectionsManager.getInstance(((ha5) obj).n1.a).cancelRequest(i, true);
                break;
            case 7:
                ((yd6) obj).getConnectionsManager().cancelRequest(i, true);
                break;
            case 8:
                ((h0a) obj).getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                ((ntb) obj).b0(i);
                break;
        }
    }
}
