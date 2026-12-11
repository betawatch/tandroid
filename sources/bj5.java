// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dj5 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ bj5(dj5 dj5Var, String str, int i, byte b) {
        this.a = b;
        this.b = dj5Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                dj5 dj5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (dj5Var.e != null) {
                    dj5Var.e = null;
                    am.f3(new bj5(dj5Var, str, i, (byte) 1));
                    break;
                }
                break;
            default:
                dj5 dj5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                dj5Var2.e = null;
                if (!ve2.T(dj5Var2.x.L1) && dj5Var2.x.M1 != null) {
                    arrayList = new ArrayList(dj5Var2.x.M1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new ou6((Object) dj5Var2, (Object) str2, i2, (Object) arrayList2, (byte) 27));
                } else {
                    dj5Var2.h = false;
                }
                dj5Var2.d.g(str2, ve2.w(3, dj5Var2.x.L1), false, true, false, ve2.T(dj5Var2.x.L1) ? dj5Var2.x.L1.id : 0L, false, 2, i2);
                break;
        }
    }
}
