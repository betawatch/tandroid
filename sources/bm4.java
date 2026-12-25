// default package

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class bm4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fm4 b;

    public /* synthetic */ bm4(fm4 fm4Var, byte b) {
        this.a = b;
        this.b = fm4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        fm4 fm4Var = this.b;
        switch (b) {
            case 0:
                fm4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                fm4Var.i = a.p();
                if (e41.a) {
                    rk4.b("start upload on slow network = " + fm4Var.i);
                }
                int i2 = fm4Var.i ? 1 : 8;
                while (i < i2) {
                    fm4Var.d();
                    i++;
                }
                fm4Var.e();
                break;
            case 1:
                SparseIntArray sparseIntArray = fm4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(fm4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                break;
            case 2:
                fm4Var.q.clear();
                break;
            default:
                fm4Var.e();
                break;
        }
    }
}
