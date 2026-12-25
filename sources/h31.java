// default package

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class h31 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ h31(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(yuc.w0).cancelRequest(i, true);
                break;
            default:
                uo6 D0 = uo6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        qo6 qo6Var = (qo6) ((Map.Entry) it.next()).getValue();
                        if (qo6Var.c == i) {
                            ConnectionsManager.getInstance(qo6Var.d).cancelRequest(i, true);
                            it.remove();
                            qo6Var.a();
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
