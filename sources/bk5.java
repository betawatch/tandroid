// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bk5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk5 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ bk5(dk5 dk5Var, String str, int i, byte b) {
        this.a = b;
        this.b = dk5Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                dk5 dk5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (dk5Var.e != null) {
                    dk5Var.e = null;
                    bm.f3(new bk5(dk5Var, str, i, (byte) 1));
                    break;
                }
                break;
            default:
                dk5 dk5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                dk5Var2.e = null;
                if (!bf2.T(dk5Var2.x.L1) && dk5Var2.x.M1 != null) {
                    arrayList = new ArrayList(dk5Var2.x.M1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new pv6((Object) dk5Var2, (Object) str2, i2, (Object) arrayList2, (byte) 27));
                } else {
                    dk5Var2.h = false;
                }
                dk5Var2.d.g(str2, bf2.w(3, dk5Var2.x.L1), false, true, false, bf2.T(dk5Var2.x.L1) ? dk5Var2.x.L1.id : 0L, false, 2, i2);
                break;
        }
    }
}
