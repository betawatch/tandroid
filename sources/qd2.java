// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qd2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ qd2(rd2 rd2Var, String str, byte b) {
        this.a = b;
        this.b = rd2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                rd2 rd2Var = this.b;
                String str = this.c;
                rd2Var.getClass();
                cm.f3(new qd2(rd2Var, str, (byte) 1));
                break;
            default:
                rd2 rd2Var2 = this.b;
                String str2 = this.c;
                rd2Var2.f = null;
                Utilities.g.b(new hq1(rd2Var2, str2, new ArrayList(rd2Var2.h.w), (byte) 14));
                break;
        }
    }
}
