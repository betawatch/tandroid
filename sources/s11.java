// default package

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class s11 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ s11(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(djc.t0).cancelRequest(i, true);
                break;
            default:
                jh6 D0 = jh6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        fh6 fh6Var = (fh6) ((Map.Entry) it.next()).getValue();
                        if (fh6Var.c == i) {
                            ConnectionsManager.getInstance(fh6Var.d).cancelRequest(i, true);
                            it.remove();
                            fh6Var.a();
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
