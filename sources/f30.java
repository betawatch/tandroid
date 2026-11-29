// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h30 b;
    public final /* synthetic */ String c;

    public /* synthetic */ f30(h30 h30Var, String str, byte b) {
        this.a = b;
        this.b = h30Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                h30 h30Var = this.b;
                String str = this.c;
                h30Var.f = null;
                hm.c3(new f30(h30Var, str, (byte) 1));
                break;
            default:
                h30 h30Var2 = this.b;
                String str2 = this.c;
                h30Var2.getClass();
                Utilities.g.c(new g30(h30Var2, str2, new ArrayList(h30Var2.n.q2)));
                break;
        }
    }
}
