// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qb2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ pb2(qb2 qb2Var, String str, byte b) {
        this.a = b;
        this.b = qb2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                qb2 qb2Var = this.b;
                String str = this.c;
                qb2Var.getClass();
                hm.c3(new pb2(qb2Var, str, (byte) 1));
                break;
            default:
                qb2 qb2Var2 = this.b;
                String str2 = this.c;
                qb2Var2.f = null;
                Utilities.g.c(new oo1(qb2Var2, str2, new ArrayList(qb2Var2.h.w), (byte) 18));
                break;
        }
    }
}
