// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class rd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ae4 b;
    public final /* synthetic */ be4 c;

    public /* synthetic */ rd4(ae4 ae4Var, be4 be4Var, byte b) {
        this.a = b;
        this.b = ae4Var;
        this.c = be4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ae4 ae4Var = this.b;
                be4 be4Var = this.c;
                ArrayList arrayList = ae4Var.m;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    ae4Var.m = arrayList;
                }
                if (be4Var != null && !arrayList.contains(be4Var)) {
                    ae4Var.m.add(be4Var);
                }
                if (!ae4Var.m.isEmpty()) {
                    Utilities.d.a(ae4Var.f1);
                }
                if (be4Var != null && ae4Var.Y != 1 && ae4Var.Y != 0) {
                    be4Var.a();
                    break;
                }
                break;
            default:
                ae4 ae4Var2 = this.b;
                be4 be4Var2 = this.c;
                if (ae4Var2.m != null) {
                    ve4.d("FileLoadOperation " + ae4Var2.r + " removing stream listener " + be4Var2);
                    ae4Var2.m.remove(be4Var2);
                    break;
                }
                break;
        }
    }
}
