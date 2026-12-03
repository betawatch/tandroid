// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ih5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh5 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ ih5(kh5 kh5Var, String str, int i, byte b) {
        this.a = b;
        this.b = kh5Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                kh5 kh5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (kh5Var.e != null) {
                    kh5Var.e = null;
                    ol.d3(new ih5(kh5Var, str, i, (byte) 1));
                    break;
                }
                break;
            default:
                kh5 kh5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                kh5Var2.e = null;
                if (!ne2.T(kh5Var2.x.L1) && kh5Var2.x.M1 != null) {
                    arrayList = new ArrayList(kh5Var2.x.M1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.c(new dt6((Object) kh5Var2, (Object) str2, i2, (Object) arrayList2, (byte) 27));
                } else {
                    kh5Var2.h = false;
                }
                kh5Var2.d.g(str2, ne2.w(3, kh5Var2.x.L1), false, true, false, ne2.T(kh5Var2.x.L1) ? kh5Var2.x.L1.id : 0L, false, 2, i2);
                break;
        }
    }
}
