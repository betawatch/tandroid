// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class gk5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hk5 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ gk5(hk5 hk5Var, String str, int i, byte b) {
        this.a = b;
        this.b = hk5Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                hk5 hk5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (hk5Var.e != null) {
                    hk5Var.e = null;
                    nm.h3(new gk5(hk5Var, str, i, (byte) 1));
                    break;
                }
                break;
            default:
                hk5 hk5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                hk5Var2.e = null;
                if (!qe2.T(hk5Var2.x.O1) && hk5Var2.x.P1 != null) {
                    arrayList = new ArrayList(hk5Var2.x.P1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new ww6(hk5Var2, str2, i2, arrayList2, (byte) 27));
                } else {
                    hk5Var2.h = false;
                }
                hk5Var2.d.g(str2, qe2.w(3, hk5Var2.x.O1), false, true, false, qe2.T(hk5Var2.x.O1) ? hk5Var2.x.O1.id : 0L, false, 2, i2);
                break;
        }
    }
}
