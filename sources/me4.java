// default package

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class me4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe4 b;

    public /* synthetic */ me4(qe4 qe4Var, byte b) {
        this.a = b;
        this.b = qe4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        qe4 qe4Var = this.b;
        switch (b) {
            case 0:
                qe4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                qe4Var.i = a.p();
                if (f21.a) {
                    fd4.b("start upload on slow network = " + qe4Var.i);
                }
                int i2 = qe4Var.i ? 1 : 8;
                while (i < i2) {
                    qe4Var.d();
                    i++;
                }
                qe4Var.e();
                break;
            case 1:
                SparseIntArray sparseIntArray = qe4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(qe4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                break;
            case 2:
                qe4Var.q.clear();
                break;
            default:
                qe4Var.e();
                break;
        }
    }
}
