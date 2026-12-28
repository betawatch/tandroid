// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gy7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hy7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ gy7(hy7 hy7Var, String str, byte b) {
        this.a = b;
        this.b = hy7Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                hy7 hy7Var = this.b;
                String str = this.c;
                hy7Var.getClass();
                nm.h3(new gy7(hy7Var, str, r1));
                break;
            default:
                hy7 hy7Var2 = this.b;
                String str2 = this.c;
                v3a v3aVar = hy7Var2.h;
                int i = hy7Var2.n.s;
                v3aVar.g(str2, true, (i == 1 || i == 3) ? (byte) 0 : (byte) 1, true, false, 0L, false, 0, 0);
                Utilities.g.b(new jg7(hy7Var2, str2, new ArrayList(hy7Var2.n.x), (byte) 24));
                break;
        }
    }
}
