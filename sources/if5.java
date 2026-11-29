// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class if5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kf5 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ if5(kf5 kf5Var, String str, int i, byte b) {
        this.a = b;
        this.b = kf5Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                kf5 kf5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (kf5Var.e != null) {
                    kf5Var.e = null;
                    hm.c3(new if5(kf5Var, str, i, (byte) 1));
                    break;
                }
                break;
            default:
                kf5 kf5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                kf5Var2.e = null;
                if (!de2.T(kf5Var2.x.P1) && kf5Var2.x.Q1 != null) {
                    arrayList = new ArrayList(kf5Var2.x.Q1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.c(new er6((Object) kf5Var2, (Object) str2, i2, (Object) arrayList2, (byte) 27));
                } else {
                    kf5Var2.h = false;
                }
                kf5Var2.d.g(str2, de2.w(3, kf5Var2.x.P1), false, true, false, de2.T(kf5Var2.x.P1) ? kf5Var2.x.P1.id : 0L, false, 2, i2);
                break;
        }
    }
}
