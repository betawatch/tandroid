// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p30 b;
    public final /* synthetic */ String c;

    public /* synthetic */ n30(p30 p30Var, String str, byte b) {
        this.a = b;
        this.b = p30Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                p30 p30Var = this.b;
                String str = this.c;
                p30Var.f = null;
                bm.f3(new n30(p30Var, str, (byte) 1));
                break;
            default:
                p30 p30Var2 = this.b;
                String str2 = this.c;
                p30Var2.getClass();
                Utilities.g.b(new o30(p30Var2, str2, new ArrayList(p30Var2.n.m2)));
                break;
        }
    }
}
