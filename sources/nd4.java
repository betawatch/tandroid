// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class nd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wd4 b;
    public final /* synthetic */ xd4 c;

    public /* synthetic */ nd4(wd4 wd4Var, xd4 xd4Var, byte b) {
        this.a = b;
        this.b = wd4Var;
        this.c = xd4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                wd4 wd4Var = this.b;
                xd4 xd4Var = this.c;
                ArrayList arrayList = wd4Var.n;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    wd4Var.n = arrayList;
                }
                if (xd4Var != null && !arrayList.contains(xd4Var)) {
                    wd4Var.n.add(xd4Var);
                }
                if (!wd4Var.n.isEmpty()) {
                    Utilities.d.a(wd4Var.c1);
                }
                if (xd4Var != null && wd4Var.X != 1 && wd4Var.X != 0) {
                    xd4Var.a();
                    break;
                }
                break;
            default:
                wd4 wd4Var2 = this.b;
                xd4 xd4Var2 = this.c;
                if (wd4Var2.n != null) {
                    qe4.d("FileLoadOperation " + wd4Var2.r + " removing stream listener " + xd4Var2);
                    wd4Var2.n.remove(xd4Var2);
                    break;
                }
                break;
        }
    }
}
