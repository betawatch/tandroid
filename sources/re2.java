// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class re2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ se2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ re2(se2 se2Var, String str, byte b) {
        this.a = b;
        this.b = se2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                se2 se2Var = this.b;
                String str = this.c;
                se2Var.getClass();
                cn.g3(new re2(se2Var, str, (byte) 1));
                break;
            default:
                se2 se2Var2 = this.b;
                String str2 = this.c;
                se2Var2.f = null;
                Utilities.g.b(new jr1(se2Var2, str2, new ArrayList(se2Var2.h.w), (byte) 15));
                break;
        }
    }
}
