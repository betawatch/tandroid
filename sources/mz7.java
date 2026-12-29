// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class mz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nz7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ mz7(nz7 nz7Var, String str, byte b) {
        this.a = b;
        this.b = nz7Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                nz7 nz7Var = this.b;
                String str = this.c;
                nz7Var.getClass();
                nm.h3(new mz7(nz7Var, str, r1));
                break;
            default:
                nz7 nz7Var2 = this.b;
                String str2 = this.c;
                q5a q5aVar = nz7Var2.h;
                int i = nz7Var2.n.s;
                q5aVar.g(str2, true, (i == 1 || i == 3) ? (byte) 0 : (byte) 1, true, false, 0L, false, 0, 0);
                Utilities.g.b(new kh7(nz7Var2, str2, new ArrayList(nz7Var2.n.x), (byte) 26));
                break;
        }
    }
}
