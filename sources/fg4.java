// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class fg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ og4 b;
    public final /* synthetic */ String c;

    public /* synthetic */ fg4(og4 og4Var, String str, byte b) {
        this.a = b;
        this.b = og4Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 7;
        switch (this.a) {
            case 0:
                og4 og4Var = this.b;
                zf4 zf4Var = (zf4) og4Var.w.remove(this.c);
                if (zf4Var != null && ((ArrayList) zf4Var.b1.d).remove(zf4Var)) {
                    Utilities.d.b(new pf4(zf4Var, b));
                    break;
                }
                break;
            default:
                og4 og4Var2 = this.b;
                zf4 zf4Var2 = (zf4) og4Var2.w.remove(this.c);
                if (zf4Var2 != null && ((ArrayList) zf4Var2.b1.d).remove(zf4Var2)) {
                    Utilities.d.b(new pf4(zf4Var2, b));
                    break;
                }
                break;
        }
    }
}
