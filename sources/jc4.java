// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class jc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sc4 b;
    public final /* synthetic */ String c;

    public /* synthetic */ jc4(sc4 sc4Var, String str, byte b) {
        this.a = b;
        this.b = sc4Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 7;
        switch (this.a) {
            case 0:
                sc4 sc4Var = this.b;
                dc4 dc4Var = (dc4) sc4Var.w.remove(this.c);
                if (dc4Var != null && ((ArrayList) dc4Var.b1.d).remove(dc4Var)) {
                    Utilities.d.b(new tb4(dc4Var, b));
                    break;
                }
                break;
            default:
                sc4 sc4Var2 = this.b;
                dc4 dc4Var2 = (dc4) sc4Var2.w.remove(this.c);
                if (dc4Var2 != null && ((ArrayList) dc4Var2.b1.d).remove(dc4Var2)) {
                    Utilities.d.b(new tb4(dc4Var2, b));
                    break;
                }
                break;
        }
    }
}
