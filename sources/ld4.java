// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ld4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vd4 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ld4(vd4 vd4Var, String str, byte b) {
        this.a = b;
        this.b = vd4Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 7;
        switch (this.a) {
            case 0:
                vd4 vd4Var = this.b;
                fd4 fd4Var = (fd4) vd4Var.w.remove(this.c);
                if (fd4Var != null && ((ArrayList) fd4Var.e1.d).remove(fd4Var)) {
                    Utilities.d.c(new vc4(fd4Var, b));
                    break;
                }
                break;
            default:
                vd4 vd4Var2 = this.b;
                fd4 fd4Var2 = (fd4) vd4Var2.w.remove(this.c);
                if (fd4Var2 != null && ((ArrayList) fd4Var2.e1.d).remove(fd4Var2)) {
                    Utilities.d.c(new vc4(fd4Var2, b));
                    break;
                }
                break;
        }
    }
}
