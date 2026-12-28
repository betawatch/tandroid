// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ek5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fk5 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ ek5(fk5 fk5Var, String str, int i, byte b) {
        this.a = b;
        this.b = fk5Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                fk5 fk5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (fk5Var.e != null) {
                    fk5Var.e = null;
                    nm.h3(new ek5(fk5Var, str, i, (byte) 1));
                    break;
                }
                break;
            default:
                fk5 fk5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                fk5Var2.e = null;
                if (!pe2.T(fk5Var2.x.O1) && fk5Var2.x.P1 != null) {
                    arrayList = new ArrayList(fk5Var2.x.P1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new qv6(fk5Var2, str2, i2, arrayList2, (byte) 27));
                } else {
                    fk5Var2.h = false;
                }
                fk5Var2.d.g(str2, pe2.w(3, fk5Var2.x.O1), false, true, false, pe2.T(fk5Var2.x.O1) ? fk5Var2.x.O1.id : 0L, false, 2, i2);
                break;
        }
    }
}
