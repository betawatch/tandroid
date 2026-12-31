// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ev7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fv7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ev7(fv7 fv7Var, String str, byte b) {
        this.a = b;
        this.b = fv7Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                fv7 fv7Var = this.b;
                String str = this.c;
                fv7Var.getClass();
                pm.h3(new ev7(fv7Var, str, r1));
                break;
            default:
                fv7 fv7Var2 = this.b;
                String str2 = this.c;
                sz9 sz9Var = fv7Var2.h;
                int i = fv7Var2.n.s;
                sz9Var.g(str2, true, (i == 1 || i == 3) ? (byte) 0 : (byte) 1, true, false, 0L, false, 0, 0);
                Utilities.g.b(new xc7(fv7Var2, str2, new ArrayList(fv7Var2.n.x), (byte) 26));
                break;
        }
    }
}
