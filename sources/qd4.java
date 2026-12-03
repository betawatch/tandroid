// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class qd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zd4 b;
    public final /* synthetic */ ae4 c;

    public /* synthetic */ qd4(zd4 zd4Var, ae4 ae4Var, byte b) {
        this.a = b;
        this.b = zd4Var;
        this.c = ae4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                zd4 zd4Var = this.b;
                ae4 ae4Var = this.c;
                ArrayList arrayList = zd4Var.m;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    zd4Var.m = arrayList;
                }
                if (ae4Var != null && !arrayList.contains(ae4Var)) {
                    zd4Var.m.add(ae4Var);
                }
                if (!zd4Var.m.isEmpty()) {
                    Utilities.d.a(zd4Var.f1);
                }
                if (ae4Var != null && zd4Var.Y != 1 && zd4Var.Y != 0) {
                    ae4Var.a();
                    break;
                }
                break;
            default:
                zd4 zd4Var2 = this.b;
                ae4 ae4Var2 = this.c;
                if (zd4Var2.m != null) {
                    ue4.d("FileLoadOperation " + zd4Var2.r + " removing stream listener " + ae4Var2);
                    zd4Var2.m.remove(ae4Var2);
                    break;
                }
                break;
        }
    }
}
