// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class kd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ud4 b;
    public final /* synthetic */ String c;

    public /* synthetic */ kd4(ud4 ud4Var, String str, byte b) {
        this.a = b;
        this.b = ud4Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 7;
        switch (this.a) {
            case 0:
                ud4 ud4Var = this.b;
                ed4 ed4Var = (ed4) ud4Var.w.remove(this.c);
                if (ed4Var != null && ((ArrayList) ed4Var.e1.d).remove(ed4Var)) {
                    Utilities.d.c(new uc4(ed4Var, b));
                    break;
                }
                break;
            default:
                ud4 ud4Var2 = this.b;
                ed4 ed4Var2 = (ed4) ud4Var2.w.remove(this.c);
                if (ed4Var2 != null && ((ArrayList) ed4Var2.e1.d).remove(ed4Var2)) {
                    Utilities.d.c(new uc4(ed4Var2, b));
                    break;
                }
                break;
        }
    }
}
