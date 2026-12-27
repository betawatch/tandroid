// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rp5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tp5 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ rp5(tp5 tp5Var, String str, int i, byte b) {
        this.a = b;
        this.b = tp5Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                tp5 tp5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (tp5Var.e != null) {
                    tp5Var.e = null;
                    an.h3(new rp5(tp5Var, str, i, (byte) 1));
                    break;
                }
                break;
            default:
                tp5 tp5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                tp5Var2.e = null;
                if (!yg2.T(tp5Var2.x.O1) && tp5Var2.x.P1 != null) {
                    arrayList = new ArrayList(tp5Var2.x.P1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new n27((Object) tp5Var2, (Object) str2, i2, (Object) arrayList2, (byte) 27));
                } else {
                    tp5Var2.h = false;
                }
                tp5Var2.d.g(str2, yg2.w(3, tp5Var2.x.O1), false, true, false, yg2.T(tp5Var2.x.O1) ? tp5Var2.x.O1.id : 0L, false, 2, i2);
                break;
        }
    }
}
