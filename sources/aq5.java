// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aq5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq5 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ aq5(cq5 cq5Var, String str, int i, byte b) {
        this.a = b;
        this.b = cq5Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                cq5 cq5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (cq5Var.e != null) {
                    cq5Var.e = null;
                    cn.g3(new aq5(cq5Var, str, i, (byte) 1));
                    break;
                }
                break;
            default:
                cq5 cq5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                cq5Var2.e = null;
                if (!hh2.T(cq5Var2.x.O1) && cq5Var2.x.P1 != null) {
                    arrayList = new ArrayList(cq5Var2.x.P1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new u27((Object) cq5Var2, (Object) str2, i2, (Object) arrayList2, (byte) 27));
                } else {
                    cq5Var2.h = false;
                }
                cq5Var2.d.g(str2, hh2.w(3, cq5Var2.x.O1), false, true, false, hh2.T(cq5Var2.x.O1) ? cq5Var2.x.O1.id : 0L, false, 2, i2);
                break;
        }
    }
}
