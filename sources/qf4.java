// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class qf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zf4 b;
    public final /* synthetic */ ag4 c;

    public /* synthetic */ qf4(zf4 zf4Var, ag4 ag4Var, byte b) {
        this.a = b;
        this.b = zf4Var;
        this.c = ag4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                zf4 zf4Var = this.b;
                ag4 ag4Var = this.c;
                ArrayList arrayList = zf4Var.n;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    zf4Var.n = arrayList;
                }
                if (ag4Var != null && !arrayList.contains(ag4Var)) {
                    zf4Var.n.add(ag4Var);
                }
                if (!zf4Var.n.isEmpty()) {
                    Utilities.d.a(zf4Var.c1);
                }
                if (ag4Var != null && zf4Var.X != 1 && zf4Var.X != 0) {
                    ag4Var.a();
                    break;
                }
                break;
            default:
                zf4 zf4Var2 = this.b;
                ag4 ag4Var2 = this.c;
                if (zf4Var2.n != null) {
                    tg4.d("FileLoadOperation " + zf4Var2.r + " removing stream listener " + ag4Var2);
                    zf4Var2.n.remove(ag4Var2);
                    break;
                }
                break;
        }
    }
}
