// default package

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class mg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qg4 b;

    public /* synthetic */ mg4(qg4 qg4Var, byte b) {
        this.a = b;
        this.b = qg4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        qg4 qg4Var = this.b;
        switch (b) {
            case 0:
                qg4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                qg4Var.i = a.p();
                if (e21.a) {
                    ef4.b("start upload on slow network = " + qg4Var.i);
                }
                int i2 = qg4Var.i ? 1 : 8;
                while (i < i2) {
                    qg4Var.d();
                    i++;
                }
                qg4Var.e();
                break;
            case 1:
                SparseIntArray sparseIntArray = qg4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(qg4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                break;
            case 2:
                qg4Var.q.clear();
                break;
            default:
                qg4Var.e();
                break;
        }
    }
}
