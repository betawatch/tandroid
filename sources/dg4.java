// default package

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class dg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg4 b;

    public /* synthetic */ dg4(hg4 hg4Var, byte b) {
        this.a = b;
        this.b = hg4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        hg4 hg4Var = this.b;
        switch (b) {
            case 0:
                hg4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                hg4Var.i = a.p();
                if (e21.a) {
                    ve4.b("start upload on slow network = " + hg4Var.i);
                }
                int i2 = hg4Var.i ? 1 : 8;
                while (i < i2) {
                    hg4Var.d();
                    i++;
                }
                hg4Var.e();
                break;
            case 1:
                SparseIntArray sparseIntArray = hg4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(hg4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                break;
            case 2:
                hg4Var.q.clear();
                break;
            default:
                hg4Var.e();
                break;
        }
    }
}
