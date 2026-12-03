// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f42 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g42 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ f42(g42 g42Var, String str, int i, byte b) {
        this.a = b;
        this.b = g42Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                g42 g42Var = this.b;
                String str = this.c;
                int i = this.d;
                g42Var.getClass();
                pl.e3(new f42(g42Var, str, i, (byte) 1));
                break;
            default:
                g42 g42Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                g42Var2.getClass();
                int i3 = ygc.t0;
                Utilities.g.b(new h01(g42Var2, str2, new ArrayList(jx2.r(i3).Z.values()), new ArrayList(jx2.r(i3).f0), i3, i2));
                break;
        }
    }
}
