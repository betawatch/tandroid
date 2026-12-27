// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n58 b;
    public final /* synthetic */ String c;

    public /* synthetic */ m58(n58 n58Var, String str, byte b) {
        this.a = b;
        this.b = n58Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                n58 n58Var = this.b;
                String str = this.c;
                n58Var.getClass();
                an.h3(new m58(n58Var, str, r1));
                break;
            default:
                n58 n58Var2 = this.b;
                String str2 = this.c;
                oda odaVar = n58Var2.h;
                int i = n58Var2.n.s;
                odaVar.g(str2, true, (i == 1 || i == 3) ? (byte) 0 : (byte) 1, true, false, 0L, false, 0, 0);
                Utilities.g.b(new rn7(n58Var2, str2, new ArrayList(n58Var2.n.x), (byte) 24));
                break;
        }
    }
}
