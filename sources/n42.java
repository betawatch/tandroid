// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n42 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o42 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ n42(o42 o42Var, String str, int i, byte b) {
        this.a = b;
        this.b = o42Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                o42 o42Var = this.b;
                String str = this.c;
                int i = this.d;
                o42Var.getClass();
                bm.f3(new n42(o42Var, str, i, (byte) 1));
                break;
            default:
                o42 o42Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                o42Var2.getClass();
                int i3 = njc.t0;
                Utilities.g.b(new r01(o42Var2, str2, new ArrayList(sx2.r(i3).Z.values()), new ArrayList(sx2.r(i3).f0), i3, i2));
                break;
        }
    }
}
