// default package

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class m11 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ m11(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(yhf.w0).cancelRequest(i, true);
                break;
            default:
                md6 D0 = md6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        id6 id6Var = (id6) ((Map.Entry) it.next()).getValue();
                        if (id6Var.c == i) {
                            ConnectionsManager.getInstance(id6Var.d).cancelRequest(i, true);
                            it.remove();
                            id6Var.a();
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
