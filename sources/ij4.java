// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ij4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rj4 b;
    public final /* synthetic */ sj4 c;

    public /* synthetic */ ij4(rj4 rj4Var, sj4 sj4Var, byte b) {
        this.a = b;
        this.b = rj4Var;
        this.c = sj4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                rj4 rj4Var = this.b;
                sj4 sj4Var = this.c;
                ArrayList arrayList = rj4Var.n;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    rj4Var.n = arrayList;
                }
                if (sj4Var != null && !arrayList.contains(sj4Var)) {
                    rj4Var.n.add(sj4Var);
                }
                if (!rj4Var.n.isEmpty()) {
                    Utilities.d.a(rj4Var.g1);
                }
                if (sj4Var != null && rj4Var.Z != 1 && rj4Var.Z != 0) {
                    sj4Var.a();
                    break;
                }
                break;
            default:
                rj4 rj4Var2 = this.b;
                sj4 sj4Var2 = this.c;
                if (rj4Var2.n != null) {
                    mk4.d("FileLoadOperation " + rj4Var2.s + " removing stream listener " + sj4Var2);
                    rj4Var2.n.remove(sj4Var2);
                    break;
                }
                break;
        }
    }
}
