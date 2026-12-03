// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cc2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ bc2(cc2 cc2Var, String str, byte b) {
        this.a = b;
        this.b = cc2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                cc2 cc2Var = this.b;
                String str = this.c;
                cc2Var.getClass();
                pl.e3(new bc2(cc2Var, str, (byte) 1));
                break;
            default:
                cc2 cc2Var2 = this.b;
                String str2 = this.c;
                cc2Var2.f = null;
                Utilities.g.b(new ko1((Object) cc2Var2, str2, (Object) new ArrayList(cc2Var2.h.w), (byte) 17));
                break;
        }
    }
}
