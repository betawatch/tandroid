// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class ge4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe4 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ge4(qe4 qe4Var, String str, byte b) {
        this.a = b;
        this.b = qe4Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 7;
        switch (this.a) {
            case 0:
                qe4 qe4Var = this.b;
                ae4 ae4Var = (ae4) qe4Var.w.remove(this.c);
                if (ae4Var != null && ((ArrayList) ae4Var.e1.d).remove(ae4Var)) {
                    Utilities.d.c(new qd4(ae4Var, b));
                    break;
                }
                break;
            default:
                qe4 qe4Var2 = this.b;
                ae4 ae4Var2 = (ae4) qe4Var2.w.remove(this.c);
                if (ae4Var2 != null && ((ArrayList) ae4Var2.e1.d).remove(ae4Var2)) {
                    Utilities.d.c(new qd4(ae4Var2, b));
                    break;
                }
                break;
        }
    }
}
