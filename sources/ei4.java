// default package

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ei4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ii4 b;

    public /* synthetic */ ei4(ii4 ii4Var, byte b) {
        this.a = b;
        this.b = ii4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        ii4 ii4Var = this.b;
        switch (b) {
            case 0:
                ii4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                ii4Var.i = a.p();
                if (z21.a) {
                    ug4.b("start upload on slow network = " + ii4Var.i);
                }
                int i2 = ii4Var.i ? 1 : 8;
                while (i < i2) {
                    ii4Var.d();
                    i++;
                }
                ii4Var.e();
                break;
            case 1:
                SparseIntArray sparseIntArray = ii4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(ii4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                break;
            case 2:
                ii4Var.q.clear();
                break;
            default:
                ii4Var.e();
                break;
        }
    }
}
