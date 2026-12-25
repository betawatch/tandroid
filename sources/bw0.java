// default package

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class bw0 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bw0(Object obj, int i, byte b) {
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
                ConnectionsManager.getInstance(((fw0) obj).a).cancelRequest(i, true);
                break;
            case 1:
                ((yh1) obj).o0(i);
                break;
            case 2:
                ((gx1) obj).a.getConnectionsManager().cancelRequest(i, true);
                break;
            case 3:
                float f = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj).H3.getConnectionsManager().cancelRequest(i, true);
                break;
            case 4:
                id2 id2Var = (id2) obj;
                id2Var.S0 = false;
                id2Var.b = null;
                id2Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 5:
                ConnectionsManager.getInstance(((n84) ((k84) obj).c.b).J.g1).cancelRequest(i, true);
                break;
            case 6:
                ConnectionsManager.getInstance(((ul5) obj).m1.a).cancelRequest(i, true);
                break;
            case 7:
                ((bq6) obj).getConnectionsManager().cancelRequest(i, true);
                break;
            case 8:
                ((bfa) obj).getConnectionsManager().cancelRequest(i, true);
                break;
            case 9:
                ((hac) obj).k0(i);
                break;
            default:
                dwc dwcVar = (dwc) obj;
                dwcVar.p = false;
                ConnectionsManager.getInstance(dwcVar.b).cancelRequest(i, true);
                break;
        }
    }
}
