// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class li4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui4 b;
    public final /* synthetic */ vi4 c;

    public /* synthetic */ li4(ui4 ui4Var, vi4 vi4Var, byte b) {
        this.a = b;
        this.b = ui4Var;
        this.c = vi4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ui4 ui4Var = this.b;
                vi4 vi4Var = this.c;
                ArrayList arrayList = ui4Var.m;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    ui4Var.m = arrayList;
                }
                if (vi4Var != null && !arrayList.contains(vi4Var)) {
                    ui4Var.m.add(vi4Var);
                }
                if (!ui4Var.m.isEmpty()) {
                    Utilities.d.a(ui4Var.f1);
                }
                if (vi4Var != null && ui4Var.Y != 1 && ui4Var.Y != 0) {
                    vi4Var.a();
                    break;
                }
                break;
            default:
                ui4 ui4Var2 = this.b;
                vi4 vi4Var2 = this.c;
                if (ui4Var2.m != null) {
                    pj4.d("FileLoadOperation " + ui4Var2.r + " removing stream listener " + vi4Var2);
                    ui4Var2.m.remove(vi4Var2);
                    break;
                }
                break;
        }
    }
}
