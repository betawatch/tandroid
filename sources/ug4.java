// default package

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ug4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg4 b;

    public /* synthetic */ ug4(yg4 yg4Var, byte b) {
        this.a = b;
        this.b = yg4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        yg4 yg4Var = this.b;
        switch (b) {
            case 0:
                yg4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                yg4Var.i = a.p();
                if (o21.a) {
                    mf4.b("start upload on slow network = " + yg4Var.i);
                }
                int i2 = yg4Var.i ? 1 : 8;
                while (i < i2) {
                    yg4Var.d();
                    i++;
                }
                yg4Var.e();
                break;
            case 1:
                SparseIntArray sparseIntArray = yg4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(yg4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                break;
            case 2:
                yg4Var.q.clear();
                break;
            default:
                yg4Var.e();
                break;
        }
    }
}
