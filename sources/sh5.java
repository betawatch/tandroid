// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sh5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uh5 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ sh5(uh5 uh5Var, String str, int i, byte b) {
        this.a = b;
        this.b = uh5Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                uh5 uh5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (uh5Var.e != null) {
                    uh5Var.e = null;
                    pl.e3(new sh5(uh5Var, str, i, (byte) 1));
                    break;
                }
                break;
            default:
                uh5 uh5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                uh5Var2.e = null;
                if (!ne2.T(uh5Var2.x.L1) && uh5Var2.x.M1 != null) {
                    arrayList = new ArrayList(uh5Var2.x.M1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new pt6((Object) uh5Var2, (Object) str2, i2, (Object) arrayList2, (byte) 27));
                } else {
                    uh5Var2.h = false;
                }
                uh5Var2.d.g(str2, ne2.w(3, uh5Var2.x.L1), false, true, false, ne2.T(uh5Var2.x.L1) ? uh5Var2.x.L1.id : 0L, false, 2, i2);
                break;
        }
    }
}
