// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class mf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wf4 b;
    public final /* synthetic */ String c;

    public /* synthetic */ mf4(wf4 wf4Var, String str, byte b) {
        this.a = b;
        this.b = wf4Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 7;
        switch (this.a) {
            case 0:
                wf4 wf4Var = this.b;
                gf4 gf4Var = (gf4) wf4Var.w.remove(this.c);
                if (gf4Var != null && ((ArrayList) gf4Var.e1.d).remove(gf4Var)) {
                    Utilities.d.b(new we4(gf4Var, b));
                    break;
                }
                break;
            default:
                wf4 wf4Var2 = this.b;
                gf4 gf4Var2 = (gf4) wf4Var2.w.remove(this.c);
                if (gf4Var2 != null && ((ArrayList) gf4Var2.e1.d).remove(gf4Var2)) {
                    Utilities.d.b(new we4(gf4Var2, b));
                    break;
                }
                break;
        }
    }
}
