// default package

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class r11 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ r11(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(zhf.w0).cancelRequest(i, true);
                break;
            default:
                rf6 D0 = rf6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        nf6 nf6Var = (nf6) ((Map.Entry) it.next()).getValue();
                        if (nf6Var.c == i) {
                            ConnectionsManager.getInstance(nf6Var.d).cancelRequest(i, true);
                            it.remove();
                            nf6Var.a();
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
