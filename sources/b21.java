// default package

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class b21 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ b21(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(b6f.w0).cancelRequest(i, true);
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
