// default package

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class cg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg4 b;

    public /* synthetic */ cg4(gg4 gg4Var, byte b) {
        this.a = b;
        this.b = gg4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        gg4 gg4Var = this.b;
        switch (b) {
            case 0:
                gg4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                gg4Var.i = a.p();
                if (d21.a) {
                    ve4.b("start upload on slow network = " + gg4Var.i);
                }
                int i2 = gg4Var.i ? 1 : 8;
                while (i < i2) {
                    gg4Var.d();
                    i++;
                }
                gg4Var.e();
                break;
            case 1:
                SparseIntArray sparseIntArray = gg4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(gg4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                break;
            case 2:
                gg4Var.q.clear();
                break;
            default:
                gg4Var.e();
                break;
        }
    }
}
