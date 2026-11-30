// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class jc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tc4 b;
    public final /* synthetic */ String c;

    public /* synthetic */ jc4(tc4 tc4Var, String str, byte b) {
        this.a = b;
        this.b = tc4Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 7;
        switch (this.a) {
            case 0:
                tc4 tc4Var = this.b;
                dc4 dc4Var = (dc4) tc4Var.w.remove(this.c);
                if (dc4Var != null && ((ArrayList) dc4Var.e1.d).remove(dc4Var)) {
                    Utilities.d.c(new tb4(dc4Var, b));
                    break;
                }
                break;
            default:
                tc4 tc4Var2 = this.b;
                dc4 dc4Var2 = (dc4) tc4Var2.w.remove(this.c);
                if (dc4Var2 != null && ((ArrayList) dc4Var2.e1.d).remove(dc4Var2)) {
                    Utilities.d.c(new tb4(dc4Var2, b));
                    break;
                }
                break;
        }
    }
}
