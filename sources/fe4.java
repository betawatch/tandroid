// default package

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class fe4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ je4 b;

    public /* synthetic */ fe4(je4 je4Var, byte b) {
        this.a = b;
        this.b = je4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        je4 je4Var = this.b;
        switch (b) {
            case 0:
                je4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                je4Var.i = a.p();
                if (g11.a) {
                    yc4.b("start upload on slow network = " + je4Var.i);
                }
                int i2 = je4Var.i ? 1 : 8;
                while (i < i2) {
                    je4Var.d();
                    i++;
                }
                je4Var.e();
                break;
            case 1:
                SparseIntArray sparseIntArray = je4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(je4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                break;
            case 2:
                je4Var.q.clear();
                break;
            default:
                je4Var.e();
                break;
        }
    }
}
