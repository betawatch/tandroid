// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class ck4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk4 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ck4(mk4 mk4Var, String str, byte b) {
        this.a = b;
        this.b = mk4Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 7;
        switch (this.a) {
            case 0:
                mk4 mk4Var = this.b;
                wj4 wj4Var = (wj4) mk4Var.w.remove(this.c);
                if (wj4Var != null && ((ArrayList) wj4Var.f1.d).remove(wj4Var)) {
                    Utilities.d.b(new mj4(wj4Var, b));
                    break;
                }
                break;
            default:
                mk4 mk4Var2 = this.b;
                wj4 wj4Var2 = (wj4) mk4Var2.w.remove(this.c);
                if (wj4Var2 != null && ((ArrayList) wj4Var2.f1.d).remove(wj4Var2)) {
                    Utilities.d.b(new mj4(wj4Var2, b));
                    break;
                }
                break;
        }
    }
}
