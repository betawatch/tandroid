// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class ek4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ok4 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ek4(ok4 ok4Var, String str, byte b) {
        this.a = b;
        this.b = ok4Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 7;
        switch (this.a) {
            case 0:
                ok4 ok4Var = this.b;
                yj4 yj4Var = (yj4) ok4Var.w.remove(this.c);
                if (yj4Var != null && ((ArrayList) yj4Var.f1.d).remove(yj4Var)) {
                    Utilities.d.b(new oj4(yj4Var, b));
                    break;
                }
                break;
            default:
                ok4 ok4Var2 = this.b;
                yj4 yj4Var2 = (yj4) ok4Var2.w.remove(this.c);
                if (yj4Var2 != null && ((ArrayList) yj4Var2.f1.d).remove(yj4Var2)) {
                    Utilities.d.b(new oj4(yj4Var2, b));
                    break;
                }
                break;
        }
    }
}
