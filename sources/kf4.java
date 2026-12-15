// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class kf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uf4 b;
    public final /* synthetic */ String c;

    public /* synthetic */ kf4(uf4 uf4Var, String str, byte b) {
        this.a = b;
        this.b = uf4Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 7;
        switch (this.a) {
            case 0:
                uf4 uf4Var = this.b;
                ef4 ef4Var = (ef4) uf4Var.w.remove(this.c);
                if (ef4Var != null && ((ArrayList) ef4Var.e1.d).remove(ef4Var)) {
                    Utilities.d.b(new ue4(ef4Var, b));
                    break;
                }
                break;
            default:
                uf4 uf4Var2 = this.b;
                ef4 ef4Var2 = (ef4) uf4Var2.w.remove(this.c);
                if (ef4Var2 != null && ((ArrayList) ef4Var2.e1.d).remove(ef4Var2)) {
                    Utilities.d.b(new ue4(ef4Var2, b));
                    break;
                }
                break;
        }
    }
}
