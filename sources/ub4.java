// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ub4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dc4 b;
    public final /* synthetic */ ec4 c;

    public /* synthetic */ ub4(dc4 dc4Var, ec4 ec4Var, byte b) {
        this.a = b;
        this.b = dc4Var;
        this.c = ec4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                dc4 dc4Var = this.b;
                ec4 ec4Var = this.c;
                ArrayList arrayList = dc4Var.n;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    dc4Var.n = arrayList;
                }
                if (ec4Var != null && !arrayList.contains(ec4Var)) {
                    dc4Var.n.add(ec4Var);
                }
                if (!dc4Var.n.isEmpty()) {
                    Utilities.d.a(dc4Var.c1);
                }
                if (ec4Var != null && dc4Var.X != 1 && dc4Var.X != 0) {
                    ec4Var.a();
                    break;
                }
                break;
            default:
                dc4 dc4Var2 = this.b;
                ec4 ec4Var2 = this.c;
                if (dc4Var2.n != null) {
                    xc4.d("FileLoadOperation " + dc4Var2.r + " removing stream listener " + ec4Var2);
                    dc4Var2.n.remove(ec4Var2);
                    break;
                }
                break;
        }
    }
}
