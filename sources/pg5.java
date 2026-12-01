// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pg5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rg5 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ pg5(rg5 rg5Var, String str, int i, byte b) {
        this.a = b;
        this.b = rg5Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                rg5 rg5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (rg5Var.e != null) {
                    rg5Var.e = null;
                    gl.d3(new pg5(rg5Var, str, i, (byte) 1));
                    break;
                }
                break;
            default:
                rg5 rg5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                rg5Var2.e = null;
                if (!ae2.T(rg5Var2.x.L1) && rg5Var2.x.M1 != null) {
                    arrayList = new ArrayList(rg5Var2.x.M1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.c(new ls6((Object) rg5Var2, (Object) str2, i2, (Object) arrayList2, (byte) 27));
                } else {
                    rg5Var2.h = false;
                }
                rg5Var2.d.g(str2, ae2.w(3, rg5Var2.x.L1), false, true, false, ae2.T(rg5Var2.x.L1) ? rg5Var2.x.L1.id : 0L, false, 2, i2);
                break;
        }
    }
}
