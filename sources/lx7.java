// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mx7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ lx7(mx7 mx7Var, String str, byte b) {
        this.a = b;
        this.b = mx7Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                mx7 mx7Var = this.b;
                String str = this.c;
                mx7Var.getClass();
                bm.f3(new lx7(mx7Var, str, r1));
                break;
            default:
                mx7 mx7Var2 = this.b;
                String str2 = this.c;
                p3a p3aVar = mx7Var2.h;
                int i = mx7Var2.n.s;
                p3aVar.g(str2, true, (i == 1 || i == 3) ? (byte) 0 : (byte) 1, true, false, 0L, false, 0, 0);
                Utilities.g.b(new sj7(mx7Var2, str2, new ArrayList(mx7Var2.n.x), (byte) 17));
                break;
        }
    }
}
