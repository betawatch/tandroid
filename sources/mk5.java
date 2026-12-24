// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mk5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ok5 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ mk5(ok5 ok5Var, String str, int i, byte b) {
        this.a = b;
        this.b = ok5Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                ok5 ok5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (ok5Var.e != null) {
                    ok5Var.e = null;
                    bm.g3(new mk5(ok5Var, str, i, (byte) 1));
                    break;
                }
                break;
            default:
                ok5 ok5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                ok5Var2.e = null;
                if (!bf2.T(ok5Var2.x.L1) && ok5Var2.x.M1 != null) {
                    arrayList = new ArrayList(ok5Var2.x.M1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new rw6((Object) ok5Var2, (Object) str2, i2, (Object) arrayList2, (byte) 27));
                } else {
                    ok5Var2.h = false;
                }
                ok5Var2.d.g(str2, bf2.w(3, ok5Var2.x.L1), false, true, false, bf2.T(ok5Var2.x.L1) ? ok5Var2.x.L1.id : 0L, false, 2, i2);
                break;
        }
    }
}
