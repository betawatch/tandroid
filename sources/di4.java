// default package

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class di4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hi4 b;

    public /* synthetic */ di4(hi4 hi4Var, byte b) {
        this.a = b;
        this.b = hi4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        hi4 hi4Var = this.b;
        switch (b) {
            case 0:
                hi4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                hi4Var.i = a.p();
                if (y21.a) {
                    tg4.b("start upload on slow network = " + hi4Var.i);
                }
                int i2 = hi4Var.i ? 1 : 8;
                while (i < i2) {
                    hi4Var.d();
                    i++;
                }
                hi4Var.e();
                break;
            case 1:
                SparseIntArray sparseIntArray = hi4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(hi4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                break;
            case 2:
                hi4Var.q.clear();
                break;
            default:
                hi4Var.e();
                break;
        }
    }
}
