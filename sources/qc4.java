// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class qc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ad4 b;
    public final /* synthetic */ String c;

    public /* synthetic */ qc4(ad4 ad4Var, String str, byte b) {
        this.a = b;
        this.b = ad4Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 7;
        switch (this.a) {
            case 0:
                ad4 ad4Var = this.b;
                kc4 kc4Var = (kc4) ad4Var.w.remove(this.c);
                if (kc4Var != null && ((ArrayList) kc4Var.e1.d).remove(kc4Var)) {
                    Utilities.d.c(new ac4(kc4Var, b));
                    break;
                }
                break;
            default:
                ad4 ad4Var2 = this.b;
                kc4 kc4Var2 = (kc4) ad4Var2.w.remove(this.c);
                if (kc4Var2 != null && ((ArrayList) kc4Var2.e1.d).remove(kc4Var2)) {
                    Utilities.d.c(new ac4(kc4Var2, b));
                    break;
                }
                break;
        }
    }
}
