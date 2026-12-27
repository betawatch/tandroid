// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pp5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rp5 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ pp5(rp5 rp5Var, String str, int i, byte b) {
        this.a = b;
        this.b = rp5Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                rp5 rp5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (rp5Var.e != null) {
                    rp5Var.e = null;
                    an.h3(new pp5(rp5Var, str, i, (byte) 1));
                    break;
                }
                break;
            default:
                rp5 rp5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                rp5Var2.e = null;
                if (!xg2.T(rp5Var2.x.O1) && rp5Var2.x.P1 != null) {
                    arrayList = new ArrayList(rp5Var2.x.P1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new z17((Object) rp5Var2, (Object) str2, i2, (Object) arrayList2, (byte) 27));
                } else {
                    rp5Var2.h = false;
                }
                rp5Var2.d.g(str2, xg2.w(3, rp5Var2.x.O1), false, true, false, xg2.T(rp5Var2.x.O1) ? rp5Var2.x.O1.id : 0L, false, 2, i2);
                break;
        }
    }
}
