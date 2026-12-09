// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cj5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ej5 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ cj5(ej5 ej5Var, String str, int i, byte b) {
        this.a = b;
        this.b = ej5Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                ej5 ej5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (ej5Var.e != null) {
                    ej5Var.e = null;
                    bm.f3(new cj5(ej5Var, str, i, (byte) 1));
                    break;
                }
                break;
            default:
                ej5 ej5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                ej5Var2.e = null;
                if (!we2.T(ej5Var2.x.L1) && ej5Var2.x.M1 != null) {
                    arrayList = new ArrayList(ej5Var2.x.M1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new av6((Object) ej5Var2, (Object) str2, i2, (Object) arrayList2, (byte) 27));
                } else {
                    ej5Var2.h = false;
                }
                ej5Var2.d.g(str2, we2.w(3, ej5Var2.x.L1), false, true, false, we2.T(ej5Var2.x.L1) ? ej5Var2.x.L1.id : 0L, false, 2, i2);
                break;
        }
    }
}
