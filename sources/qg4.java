// default package

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class qg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ug4 b;

    public /* synthetic */ qg4(ug4 ug4Var, byte b) {
        this.a = b;
        this.b = ug4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        ug4 ug4Var = this.b;
        switch (b) {
            case 0:
                ug4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                ug4Var.i = a.p();
                if (j21.a) {
                    if4.b("start upload on slow network = " + ug4Var.i);
                }
                int i2 = ug4Var.i ? 1 : 8;
                while (i < i2) {
                    ug4Var.d();
                    i++;
                }
                ug4Var.e();
                break;
            case 1:
                SparseIntArray sparseIntArray = ug4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(ug4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                break;
            case 2:
                ug4Var.q.clear();
                break;
            default:
                ug4Var.e();
                break;
        }
    }
}
