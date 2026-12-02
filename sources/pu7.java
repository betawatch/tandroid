// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qu7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ pu7(qu7 qu7Var, String str, byte b) {
        this.a = b;
        this.b = qu7Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                qu7 qu7Var = this.b;
                String str = this.c;
                qu7Var.getClass();
                ol.d3(new pu7(qu7Var, str, r1));
                break;
            default:
                qu7 qu7Var2 = this.b;
                String str2 = this.c;
                c1a c1aVar = qu7Var2.h;
                int i = qu7Var2.n.s;
                c1aVar.g(str2, true, (i == 1 || i == 3) ? (byte) 0 : (byte) 1, true, false, 0L, false, 0, 0);
                Utilities.g.c(new uh7(qu7Var2, str2, new ArrayList(qu7Var2.n.x), (byte) 17));
                break;
        }
    }
}
