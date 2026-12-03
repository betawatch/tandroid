// default package

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class i11 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ i11(int i, byte b) {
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
                qf6 D0 = qf6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        mf6 mf6Var = (mf6) ((Map.Entry) it.next()).getValue();
                        if (mf6Var.c == i) {
                            ConnectionsManager.getInstance(mf6Var.d).cancelRequest(i, true);
                            it.remove();
                            mf6Var.a();
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
