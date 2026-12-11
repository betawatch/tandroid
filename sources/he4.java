// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class he4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe4 b;
    public final /* synthetic */ re4 c;

    public /* synthetic */ he4(qe4 qe4Var, re4 re4Var, byte b) {
        this.a = b;
        this.b = qe4Var;
        this.c = re4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                qe4 qe4Var = this.b;
                re4 re4Var = this.c;
                ArrayList arrayList = qe4Var.m;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    qe4Var.m = arrayList;
                }
                if (re4Var != null && !arrayList.contains(re4Var)) {
                    qe4Var.m.add(re4Var);
                }
                if (!qe4Var.m.isEmpty()) {
                    Utilities.d.a(qe4Var.f1);
                }
                if (re4Var != null && qe4Var.Y != 1 && qe4Var.Y != 0) {
                    re4Var.a();
                    break;
                }
                break;
            default:
                qe4 qe4Var2 = this.b;
                re4 re4Var2 = this.c;
                if (qe4Var2.m != null) {
                    lf4.d("FileLoadOperation " + qe4Var2.r + " removing stream listener " + re4Var2);
                    qe4Var2.m.remove(re4Var2);
                    break;
                }
                break;
        }
    }
}
