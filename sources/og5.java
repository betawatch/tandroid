// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class og5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qg5 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ og5(qg5 qg5Var, String str, int i, byte b) {
        this.a = b;
        this.b = qg5Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                qg5 qg5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (qg5Var.e != null) {
                    qg5Var.e = null;
                    gl.d3(new og5(qg5Var, str, i, (byte) 1));
                    break;
                }
                break;
            default:
                qg5 qg5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                qg5Var2.e = null;
                if (!ae2.T(qg5Var2.x.L1) && qg5Var2.x.M1 != null) {
                    arrayList = new ArrayList(qg5Var2.x.M1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.c(new ks6((Object) qg5Var2, (Object) str2, i2, (Object) arrayList2, (byte) 27));
                } else {
                    qg5Var2.h = false;
                }
                qg5Var2.d.g(str2, ae2.w(3, qg5Var2.x.L1), false, true, false, ae2.T(qg5Var2.x.L1) ? qg5Var2.x.L1.id : 0L, false, 2, i2);
                break;
        }
    }
}
