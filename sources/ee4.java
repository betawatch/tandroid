// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ee4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ne4 b;
    public final /* synthetic */ oe4 c;

    public /* synthetic */ ee4(ne4 ne4Var, oe4 oe4Var, byte b) {
        this.a = b;
        this.b = ne4Var;
        this.c = oe4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ne4 ne4Var = this.b;
                oe4 oe4Var = this.c;
                ArrayList arrayList = ne4Var.m;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    ne4Var.m = arrayList;
                }
                if (oe4Var != null && !arrayList.contains(oe4Var)) {
                    ne4Var.m.add(oe4Var);
                }
                if (!ne4Var.m.isEmpty()) {
                    Utilities.d.a(ne4Var.f1);
                }
                if (oe4Var != null && ne4Var.Y != 1 && ne4Var.Y != 0) {
                    oe4Var.a();
                    break;
                }
                break;
            default:
                ne4 ne4Var2 = this.b;
                oe4 oe4Var2 = this.c;
                if (ne4Var2.m != null) {
                    if4.d("FileLoadOperation " + ne4Var2.r + " removing stream listener " + oe4Var2);
                    ne4Var2.m.remove(oe4Var2);
                    break;
                }
                break;
        }
    }
}
