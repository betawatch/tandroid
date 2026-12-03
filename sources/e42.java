// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e42 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f42 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ e42(f42 f42Var, String str, int i, byte b) {
        this.a = b;
        this.b = f42Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                f42 f42Var = this.b;
                String str = this.c;
                int i = this.d;
                f42Var.getClass();
                ol.d3(new e42(f42Var, str, i, (byte) 1));
                break;
            default:
                f42 f42Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                f42Var2.getClass();
                int i3 = xgc.t0;
                Utilities.g.c(new g01(f42Var2, str2, new ArrayList(ix2.r(i3).Z.values()), new ArrayList(ix2.r(i3).f0), i3, i2));
                break;
        }
    }
}
