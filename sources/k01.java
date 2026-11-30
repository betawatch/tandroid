// default package

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class k01 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ k01(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(wec.t0).cancelRequest(i, true);
                break;
            default:
                xd6 D0 = xd6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        td6 td6Var = (td6) ((Map.Entry) it.next()).getValue();
                        if (td6Var.c == i) {
                            ConnectionsManager.getInstance(td6Var.d).cancelRequest(i, true);
                            it.remove();
                            td6Var.a();
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
