// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nc2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ mc2(nc2 nc2Var, String str, byte b) {
        this.a = b;
        this.b = nc2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                nc2 nc2Var = this.b;
                String str = this.c;
                nc2Var.getClass();
                bm.g3(new mc2(nc2Var, str, (byte) 1));
                break;
            default:
                nc2 nc2Var2 = this.b;
                String str2 = this.c;
                nc2Var2.f = null;
                Utilities.g.b(new op1(nc2Var2, str2, new ArrayList(nc2Var2.h.w), (byte) 15));
                break;
        }
    }
}
