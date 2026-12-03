// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ou7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pu7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ou7(pu7 pu7Var, String str, byte b) {
        this.a = b;
        this.b = pu7Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                pu7 pu7Var = this.b;
                String str = this.c;
                pu7Var.getClass();
                ol.d3(new ou7(pu7Var, str, r1));
                break;
            default:
                pu7 pu7Var2 = this.b;
                String str2 = this.c;
                b1a b1aVar = pu7Var2.h;
                int i = pu7Var2.n.s;
                b1aVar.g(str2, true, (i == 1 || i == 3) ? (byte) 0 : (byte) 1, true, false, 0L, false, 0, 0);
                Utilities.g.c(new th7(pu7Var2, str2, new ArrayList(pu7Var2.n.x), (byte) 17));
                break;
        }
    }
}
