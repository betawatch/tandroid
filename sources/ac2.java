// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ac2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bc2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ac2(bc2 bc2Var, String str, byte b) {
        this.a = b;
        this.b = bc2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bc2 bc2Var = this.b;
                String str = this.c;
                bc2Var.getClass();
                ol.d3(new ac2(bc2Var, str, (byte) 1));
                break;
            default:
                bc2 bc2Var2 = this.b;
                String str2 = this.c;
                bc2Var2.f = null;
                Utilities.g.c(new po1(bc2Var2, str2, new ArrayList(bc2Var2.h.w), (byte) 17));
                break;
        }
    }
}
