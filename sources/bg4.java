// default package

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class bg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg4 b;

    public /* synthetic */ bg4(fg4 fg4Var, byte b) {
        this.a = b;
        this.b = fg4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        fg4 fg4Var = this.b;
        switch (b) {
            case 0:
                fg4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                fg4Var.i = a.p();
                if (d21.a) {
                    ue4.b("start upload on slow network = " + fg4Var.i);
                }
                int i2 = fg4Var.i ? 1 : 8;
                while (i < i2) {
                    fg4Var.d();
                    i++;
                }
                fg4Var.e();
                break;
            case 1:
                SparseIntArray sparseIntArray = fg4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(fg4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                break;
            case 2:
                fg4Var.q.clear();
                break;
            default:
                fg4Var.e();
                break;
        }
    }
}
