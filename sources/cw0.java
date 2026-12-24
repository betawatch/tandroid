// default package

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cw0 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cw0(Object obj, int i, byte b) {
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
                ConnectionsManager.getInstance(((gw0) obj).a).cancelRequest(i, true);
                break;
            case 1:
                ((ai1) obj).o0(i);
                break;
            case 2:
                ((ix1) obj).a.getConnectionsManager().cancelRequest(i, true);
                break;
            case 3:
                float f = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj).H3.getConnectionsManager().cancelRequest(i, true);
                break;
            case 4:
                jd2 jd2Var = (jd2) obj;
                jd2Var.S0 = false;
                jd2Var.b = null;
                jd2Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 5:
                ConnectionsManager.getInstance(((p84) ((m84) obj).c.b).J.g1).cancelRequest(i, true);
                break;
            case 6:
                ConnectionsManager.getInstance(((yl5) obj).m1.a).cancelRequest(i, true);
                break;
            case 7:
                ((eq6) obj).getConnectionsManager().cancelRequest(i, true);
                break;
            case 8:
                ((bga) obj).getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                ((qbc) obj).k0(i);
                break;
        }
    }
}
