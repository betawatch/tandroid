// default package

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class c21 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ c21(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(t9f.w0).cancelRequest(i, true);
                break;
            default:
                fj6 D0 = fj6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        bj6 bj6Var = (bj6) ((Map.Entry) it.next()).getValue();
                        if (bj6Var.c == i) {
                            ConnectionsManager.getInstance(bj6Var.d).cancelRequest(i, true);
                            it.remove();
                            bj6Var.a();
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
