// default package

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class dm4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hm4 b;

    public /* synthetic */ dm4(hm4 hm4Var, byte b) {
        this.a = b;
        this.b = hm4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        hm4 hm4Var = this.b;
        switch (b) {
            case 0:
                hm4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                hm4Var.i = a.p();
                if (g41.a) {
                    tk4.b("start upload on slow network = " + hm4Var.i);
                }
                int i2 = hm4Var.i ? 1 : 8;
                while (i < i2) {
                    hm4Var.d();
                    i++;
                }
                hm4Var.e();
                break;
            case 1:
                SparseIntArray sparseIntArray = hm4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(hm4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                break;
            case 2:
                hm4Var.q.clear();
                break;
            default:
                hm4Var.e();
                break;
        }
    }
}
