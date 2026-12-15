// default package

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class kh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oh4 b;

    public /* synthetic */ kh4(oh4 oh4Var, byte b) {
        this.a = b;
        this.b = oh4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        oh4 oh4Var = this.b;
        switch (b) {
            case 0:
                oh4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                oh4Var.i = a.p();
                if (o21.a) {
                    cg4.b("start upload on slow network = " + oh4Var.i);
                }
                int i2 = oh4Var.i ? 1 : 8;
                while (i < i2) {
                    oh4Var.d();
                    i++;
                }
                oh4Var.e();
                break;
            case 1:
                SparseIntArray sparseIntArray = oh4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(oh4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                break;
            case 2:
                oh4Var.q.clear();
                break;
            default:
                oh4Var.e();
                break;
        }
    }
}
