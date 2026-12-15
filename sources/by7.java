// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class by7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cy7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ by7(cy7 cy7Var, String str, byte b) {
        this.a = b;
        this.b = cy7Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                cy7 cy7Var = this.b;
                String str = this.c;
                cy7Var.getClass();
                bm.f3(new by7(cy7Var, str, r1));
                break;
            default:
                cy7 cy7Var2 = this.b;
                String str2 = this.c;
                s4a s4aVar = cy7Var2.h;
                int i = cy7Var2.n.s;
                s4aVar.g(str2, true, (i == 1 || i == 3) ? (byte) 0 : (byte) 1, true, false, 0L, false, 0, 0);
                Utilities.g.b(new ij7(cy7Var2, str2, new ArrayList(cy7Var2.n.x), (byte) 19));
                break;
        }
    }
}
