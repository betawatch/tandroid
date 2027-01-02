// default package

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ju0 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ju0(Object obj, int i, byte b) {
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
                ConnectionsManager.getInstance(((nu0) obj).a).cancelRequest(i, true);
                break;
            case 1:
                ((sf1) obj).n0(i);
                break;
            case 2:
                ((wt1) obj).a.getConnectionsManager().cancelRequest(i, true);
                break;
            case 3:
                float f = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj).H3.getConnectionsManager().cancelRequest(i, true);
                break;
            case 4:
                b92 b92Var = (b92) obj;
                b92Var.S0 = false;
                b92Var.b = null;
                b92Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 5:
                ConnectionsManager.getInstance(((h14) ((i6) ((iw1) obj).d).b).J.g1).cancelRequest(i, true);
                break;
            case 6:
                ConnectionsManager.getInstance(((vb5) obj).m1.a).cancelRequest(i, true);
                break;
            case 7:
                ((qe6) obj).getConnectionsManager().cancelRequest(i, true);
                break;
            case 8:
                ((jx9) obj).getConnectionsManager().cancelRequest(i, true);
                break;
            case 9:
                ((yxe) obj).j0(i);
                break;
            default:
                yif yifVar = (yif) obj;
                yifVar.p = false;
                ConnectionsManager.getInstance(yifVar.b).cancelRequest(i, true);
                break;
        }
    }
}
