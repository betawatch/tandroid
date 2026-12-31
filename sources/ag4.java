// default package

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ag4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eg4 b;

    public /* synthetic */ ag4(eg4 eg4Var, byte b) {
        this.a = b;
        this.b = eg4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        eg4 eg4Var = this.b;
        switch (b) {
            case 0:
                eg4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                eg4Var.i = a.p();
                if (n21.a) {
                    qe4.b("start upload on slow network = " + eg4Var.i);
                }
                int i2 = eg4Var.i ? 1 : 8;
                while (i < i2) {
                    eg4Var.d();
                    i++;
                }
                eg4Var.e();
                break;
            case 1:
                SparseIntArray sparseIntArray = eg4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(eg4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                break;
            case 2:
                eg4Var.q.clear();
                break;
            default:
                eg4Var.e();
                break;
        }
    }
}
