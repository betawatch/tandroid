// default package

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class tg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xg4 b;

    public /* synthetic */ tg4(xg4 xg4Var, byte b) {
        this.a = b;
        this.b = xg4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        xg4 xg4Var = this.b;
        switch (b) {
            case 0:
                xg4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                xg4Var.i = a.p();
                if (o21.a) {
                    lf4.b("start upload on slow network = " + xg4Var.i);
                }
                int i2 = xg4Var.i ? 1 : 8;
                while (i < i2) {
                    xg4Var.d();
                    i++;
                }
                xg4Var.e();
                break;
            case 1:
                SparseIntArray sparseIntArray = xg4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(xg4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                break;
            case 2:
                xg4Var.q.clear();
                break;
            default:
                xg4Var.e();
                break;
        }
    }
}
