// default package

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class le4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pe4 b;

    public /* synthetic */ le4(pe4 pe4Var, byte b) {
        this.a = b;
        this.b = pe4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        pe4 pe4Var = this.b;
        switch (b) {
            case 0:
                pe4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                pe4Var.i = a.p();
                if (g11.a) {
                    ed4.b("start upload on slow network = " + pe4Var.i);
                }
                int i2 = pe4Var.i ? 1 : 8;
                while (i < i2) {
                    pe4Var.d();
                    i++;
                }
                pe4Var.e();
                break;
            case 1:
                SparseIntArray sparseIntArray = pe4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(pe4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                break;
            case 2:
                pe4Var.q.clear();
                break;
            default:
                pe4Var.e();
                break;
        }
    }
}
