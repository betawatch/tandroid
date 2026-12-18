// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class aj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj4 b;
    public final /* synthetic */ String c;

    public /* synthetic */ aj4(kj4 kj4Var, String str, byte b) {
        this.a = b;
        this.b = kj4Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 7;
        switch (this.a) {
            case 0:
                kj4 kj4Var = this.b;
                ui4 ui4Var = (ui4) kj4Var.w.remove(this.c);
                if (ui4Var != null && ((ArrayList) ui4Var.e1.d).remove(ui4Var)) {
                    Utilities.d.b(new ki4(ui4Var, b));
                    break;
                }
                break;
            default:
                kj4 kj4Var2 = this.b;
                ui4 ui4Var2 = (ui4) kj4Var2.w.remove(this.c);
                if (ui4Var2 != null && ((ArrayList) ui4Var2.e1.d).remove(ui4Var2)) {
                    Utilities.d.b(new ki4(ui4Var2, b));
                    break;
                }
                break;
        }
    }
}
