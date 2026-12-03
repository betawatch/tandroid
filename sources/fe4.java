// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class fe4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pe4 b;
    public final /* synthetic */ String c;

    public /* synthetic */ fe4(pe4 pe4Var, String str, byte b) {
        this.a = b;
        this.b = pe4Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 7;
        switch (this.a) {
            case 0:
                pe4 pe4Var = this.b;
                zd4 zd4Var = (zd4) pe4Var.w.remove(this.c);
                if (zd4Var != null && ((ArrayList) zd4Var.e1.d).remove(zd4Var)) {
                    Utilities.d.c(new pd4(zd4Var, b));
                    break;
                }
                break;
            default:
                pe4 pe4Var2 = this.b;
                zd4 zd4Var2 = (zd4) pe4Var2.w.remove(this.c);
                if (zd4Var2 != null && ((ArrayList) zd4Var2.e1.d).remove(zd4Var2)) {
                    Utilities.d.c(new pd4(zd4Var2, b));
                    break;
                }
                break;
        }
    }
}
