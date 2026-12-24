// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ez7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fz7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ez7(fz7 fz7Var, String str, byte b) {
        this.a = b;
        this.b = fz7Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                fz7 fz7Var = this.b;
                String str = this.c;
                fz7Var.getClass();
                bm.g3(new ez7(fz7Var, str, r1));
                break;
            default:
                fz7 fz7Var2 = this.b;
                String str2 = this.c;
                m6a m6aVar = fz7Var2.h;
                int i = fz7Var2.n.s;
                m6aVar.g(str2, true, (i == 1 || i == 3) ? (byte) 0 : (byte) 1, true, false, 0L, false, 0, 0);
                Utilities.g.b(new ki7((Object) fz7Var2, (Object) str2, new ArrayList(fz7Var2.n.x), (byte) 23));
                break;
        }
    }
}
