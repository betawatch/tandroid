// default package

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class gf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kf4 b;

    public /* synthetic */ gf4(kf4 kf4Var, byte b) {
        this.a = b;
        this.b = kf4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        kf4 kf4Var = this.b;
        switch (b) {
            case 0:
                kf4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                kf4Var.i = a.p();
                if (r11.a) {
                    zd4.b("start upload on slow network = " + kf4Var.i);
                }
                int i2 = kf4Var.i ? 1 : 8;
                while (i < i2) {
                    kf4Var.d();
                    i++;
                }
                kf4Var.e();
                break;
            case 1:
                SparseIntArray sparseIntArray = kf4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(kf4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                break;
            case 2:
                kf4Var.q.clear();
                break;
            default:
                kf4Var.e();
                break;
        }
    }
}
