// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d48 b;
    public final /* synthetic */ String c;

    public /* synthetic */ c48(d48 d48Var, String str, byte b) {
        this.a = b;
        this.b = d48Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                d48 d48Var = this.b;
                String str = this.c;
                d48Var.getClass();
                cm.f3(new c48(d48Var, str, r1));
                break;
            default:
                d48 d48Var2 = this.b;
                String str2 = this.c;
                ica icaVar = d48Var2.h;
                int i = d48Var2.n.s;
                icaVar.g(str2, true, (i == 1 || i == 3) ? (byte) 0 : (byte) 1, true, false, 0L, false, 0, 0);
                Utilities.g.b(new ln7((Object) d48Var2, str2, (Object) new ArrayList(d48Var2.n.x), (byte) 20));
                break;
        }
    }
}
