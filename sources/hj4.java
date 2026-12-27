// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class hj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qj4 b;
    public final /* synthetic */ rj4 c;

    public /* synthetic */ hj4(qj4 qj4Var, rj4 rj4Var, byte b) {
        this.a = b;
        this.b = qj4Var;
        this.c = rj4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                qj4 qj4Var = this.b;
                rj4 rj4Var = this.c;
                ArrayList arrayList = qj4Var.n;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    qj4Var.n = arrayList;
                }
                if (rj4Var != null && !arrayList.contains(rj4Var)) {
                    qj4Var.n.add(rj4Var);
                }
                if (!qj4Var.n.isEmpty()) {
                    Utilities.d.a(qj4Var.g1);
                }
                if (rj4Var != null && qj4Var.Z != 1 && qj4Var.Z != 0) {
                    rj4Var.a();
                    break;
                }
                break;
            default:
                qj4 qj4Var2 = this.b;
                rj4 rj4Var2 = this.c;
                if (qj4Var2.n != null) {
                    lk4.d("FileLoadOperation " + qj4Var2.s + " removing stream listener " + rj4Var2);
                    qj4Var2.n.remove(rj4Var2);
                    break;
                }
                break;
        }
    }
}
