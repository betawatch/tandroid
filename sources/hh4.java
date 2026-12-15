// default package

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class hh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lh4 b;

    public /* synthetic */ hh4(lh4 lh4Var, byte b) {
        this.a = b;
        this.b = lh4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        lh4 lh4Var = this.b;
        switch (b) {
            case 0:
                lh4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                lh4Var.i = a.p();
                if (o21.a) {
                    zf4.b("start upload on slow network = " + lh4Var.i);
                }
                int i2 = lh4Var.i ? 1 : 8;
                while (i < i2) {
                    lh4Var.d();
                    i++;
                }
                lh4Var.e();
                break;
            case 1:
                SparseIntArray sparseIntArray = lh4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(lh4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                break;
            case 2:
                lh4Var.q.clear();
                break;
            default:
                lh4Var.e();
                break;
        }
    }
}
