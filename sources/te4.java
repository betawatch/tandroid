// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class te4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ df4 b;
    public final /* synthetic */ String c;

    public /* synthetic */ te4(df4 df4Var, String str, byte b) {
        this.a = b;
        this.b = df4Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 7;
        switch (this.a) {
            case 0:
                df4 df4Var = this.b;
                ne4 ne4Var = (ne4) df4Var.w.remove(this.c);
                if (ne4Var != null && ((ArrayList) ne4Var.e1.d).remove(ne4Var)) {
                    Utilities.d.b(new de4(ne4Var, b));
                    break;
                }
                break;
            default:
                df4 df4Var2 = this.b;
                ne4 ne4Var2 = (ne4) df4Var2.w.remove(this.c);
                if (ne4Var2 != null && ((ArrayList) ne4Var2.e1.d).remove(ne4Var2)) {
                    Utilities.d.b(new de4(ne4Var2, b));
                    break;
                }
                break;
        }
    }
}
