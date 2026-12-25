// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class d58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e58 b;
    public final /* synthetic */ String c;

    public /* synthetic */ d58(e58 e58Var, String str, byte b) {
        this.a = b;
        this.b = e58Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                e58 e58Var = this.b;
                String str = this.c;
                e58Var.getClass();
                cn.g3(new d58(e58Var, str, r1));
                break;
            default:
                e58 e58Var2 = this.b;
                String str2 = this.c;
                wca wcaVar = e58Var2.h;
                int i = e58Var2.n.s;
                wcaVar.g(str2, true, (i == 1 || i == 3) ? (byte) 0 : (byte) 1, true, false, 0L, false, 0, 0);
                Utilities.g.b(new gn7(e58Var2, str2, new ArrayList(e58Var2.n.x), (byte) 24));
                break;
        }
    }
}
