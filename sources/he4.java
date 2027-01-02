// default package

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class he4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ le4 b;

    public /* synthetic */ he4(le4 le4Var, byte b) {
        this.a = b;
        this.b = le4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        le4 le4Var = this.b;
        switch (b) {
            case 0:
                le4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                le4Var.i = a.p();
                if (i21.a) {
                    xc4.b("start upload on slow network = " + le4Var.i);
                }
                int i2 = le4Var.i ? 1 : 8;
                while (i < i2) {
                    le4Var.d();
                    i++;
                }
                le4Var.e();
                break;
            case 1:
                SparseIntArray sparseIntArray = le4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(le4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                break;
            case 2:
                le4Var.q.clear();
                break;
            default:
                le4Var.e();
                break;
        }
    }
}
