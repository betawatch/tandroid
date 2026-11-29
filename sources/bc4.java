// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class bc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kc4 b;
    public final /* synthetic */ lc4 c;

    public /* synthetic */ bc4(kc4 kc4Var, lc4 lc4Var, byte b) {
        this.a = b;
        this.b = kc4Var;
        this.c = lc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                kc4 kc4Var = this.b;
                lc4 lc4Var = this.c;
                ArrayList arrayList = kc4Var.m;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    kc4Var.m = arrayList;
                }
                if (lc4Var != null && !arrayList.contains(lc4Var)) {
                    kc4Var.m.add(lc4Var);
                }
                if (!kc4Var.m.isEmpty()) {
                    Utilities.d.a(kc4Var.f1);
                }
                if (lc4Var != null && kc4Var.Y != 1 && kc4Var.Y != 0) {
                    lc4Var.a();
                    break;
                }
                break;
            default:
                kc4 kc4Var2 = this.b;
                lc4 lc4Var2 = this.c;
                if (kc4Var2.m != null) {
                    fd4.d("FileLoadOperation " + kc4Var2.r + " removing stream listener " + lc4Var2);
                    kc4Var2.m.remove(lc4Var2);
                    break;
                }
                break;
        }
    }
}
