// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class to5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vo5 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ to5(vo5 vo5Var, String str, int i, byte b) {
        this.a = b;
        this.b = vo5Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                vo5 vo5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (vo5Var.e != null) {
                    vo5Var.e = null;
                    cm.f3(new to5(vo5Var, str, i, (byte) 1));
                    break;
                }
                break;
            default:
                vo5 vo5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                vo5Var2.e = null;
                if (!dg2.T(vo5Var2.x.O1) && vo5Var2.x.P1 != null) {
                    arrayList = new ArrayList(vo5Var2.x.P1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new i17((Object) vo5Var2, (Object) str2, i2, (Object) arrayList2, (byte) 27));
                } else {
                    vo5Var2.h = false;
                }
                vo5Var2.d.g(str2, dg2.w(3, vo5Var2.x.O1), false, true, false, dg2.T(vo5Var2.x.O1) ? vo5Var2.x.O1.id : 0L, false, 2, i2);
                break;
        }
    }
}
