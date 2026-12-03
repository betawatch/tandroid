// default package

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class h11 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ h11(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(ygc.t0).cancelRequest(i, true);
                break;
            default:
                pf6 D0 = pf6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        lf6 lf6Var = (lf6) ((Map.Entry) it.next()).getValue();
                        if (lf6Var.c == i) {
                            ConnectionsManager.getInstance(lf6Var.d).cancelRequest(i, true);
                            it.remove();
                            lf6Var.a();
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
