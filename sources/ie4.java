// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ie4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ re4 b;
    public final /* synthetic */ se4 c;

    public /* synthetic */ ie4(re4 re4Var, se4 se4Var, byte b) {
        this.a = b;
        this.b = re4Var;
        this.c = se4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                re4 re4Var = this.b;
                se4 se4Var = this.c;
                ArrayList arrayList = re4Var.m;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    re4Var.m = arrayList;
                }
                if (se4Var != null && !arrayList.contains(se4Var)) {
                    re4Var.m.add(se4Var);
                }
                if (!re4Var.m.isEmpty()) {
                    Utilities.d.a(re4Var.f1);
                }
                if (se4Var != null && re4Var.Y != 1 && re4Var.Y != 0) {
                    se4Var.a();
                    break;
                }
                break;
            default:
                re4 re4Var2 = this.b;
                se4 se4Var2 = this.c;
                if (re4Var2.m != null) {
                    mf4.d("FileLoadOperation " + re4Var2.r + " removing stream listener " + se4Var2);
                    re4Var2.m.remove(se4Var2);
                    break;
                }
                break;
        }
    }
}
