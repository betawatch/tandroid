// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s58 b;
    public final /* synthetic */ String c;

    public /* synthetic */ r58(s58 s58Var, String str, byte b) {
        this.a = b;
        this.b = s58Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                s58 s58Var = this.b;
                String str = this.c;
                s58Var.getClass();
                cn.g3(new r58(s58Var, str, r1));
                break;
            default:
                s58 s58Var2 = this.b;
                String str2 = this.c;
                wda wdaVar = s58Var2.h;
                int i = s58Var2.n.s;
                wdaVar.g(str2, true, (i == 1 || i == 3) ? (byte) 0 : (byte) 1, true, false, 0L, false, 0, 0);
                Utilities.g.b(new vn7(s58Var2, str2, new ArrayList(s58Var2.n.x), (byte) 24));
                break;
        }
    }
}
