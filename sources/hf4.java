// default package

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class hf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lf4 b;

    public /* synthetic */ hf4(lf4 lf4Var, byte b) {
        this.a = b;
        this.b = lf4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        lf4 lf4Var = this.b;
        switch (b) {
            case 0:
                lf4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                lf4Var.i = a.p();
                if (r11.a) {
                    ae4.b("start upload on slow network = " + lf4Var.i);
                }
                int i2 = lf4Var.i ? 1 : 8;
                while (i < i2) {
                    lf4Var.d();
                    i++;
                }
                lf4Var.e();
                break;
            case 1:
                SparseIntArray sparseIntArray = lf4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(lf4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                break;
            case 2:
                lf4Var.q.clear();
                break;
            default:
                lf4Var.e();
                break;
        }
    }
}
