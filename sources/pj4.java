// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class pj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yj4 b;
    public final /* synthetic */ zj4 c;

    public /* synthetic */ pj4(yj4 yj4Var, zj4 zj4Var, byte b) {
        this.a = b;
        this.b = yj4Var;
        this.c = zj4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                yj4 yj4Var = this.b;
                zj4 zj4Var = this.c;
                ArrayList arrayList = yj4Var.n;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    yj4Var.n = arrayList;
                }
                if (zj4Var != null && !arrayList.contains(zj4Var)) {
                    yj4Var.n.add(zj4Var);
                }
                if (!yj4Var.n.isEmpty()) {
                    Utilities.d.a(yj4Var.g1);
                }
                if (zj4Var != null && yj4Var.Z != 1 && yj4Var.Z != 0) {
                    zj4Var.a();
                    break;
                }
                break;
            default:
                yj4 yj4Var2 = this.b;
                zj4 zj4Var2 = this.c;
                if (yj4Var2.n != null) {
                    tk4.d("FileLoadOperation " + yj4Var2.s + " removing stream listener " + zj4Var2);
                    yj4Var2.n.remove(zj4Var2);
                    break;
                }
                break;
        }
    }
}
