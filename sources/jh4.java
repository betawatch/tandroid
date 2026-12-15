// default package

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class jh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nh4 b;

    public /* synthetic */ jh4(nh4 nh4Var, byte b) {
        this.a = b;
        this.b = nh4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        nh4 nh4Var = this.b;
        switch (b) {
            case 0:
                nh4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                nh4Var.i = a.p();
                if (o21.a) {
                    bg4.b("start upload on slow network = " + nh4Var.i);
                }
                int i2 = nh4Var.i ? 1 : 8;
                while (i < i2) {
                    nh4Var.d();
                    i++;
                }
                nh4Var.e();
                break;
            case 1:
                SparseIntArray sparseIntArray = nh4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(nh4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                break;
            case 2:
                nh4Var.q.clear();
                break;
            default:
                nh4Var.e();
                break;
        }
    }
}
