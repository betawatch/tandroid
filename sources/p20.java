// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r20 b;
    public final /* synthetic */ String c;

    public /* synthetic */ p20(r20 r20Var, String str, byte b) {
        this.a = b;
        this.b = r20Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                r20 r20Var = this.b;
                String str = this.c;
                r20Var.f = null;
                gl.d3(new p20(r20Var, str, (byte) 1));
                break;
            default:
                r20 r20Var2 = this.b;
                String str2 = this.c;
                r20Var2.getClass();
                Utilities.g.c(new q20(r20Var2, str2, new ArrayList(r20Var2.n.m2)));
                break;
        }
    }
}
