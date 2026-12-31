// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class b40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d40 b;
    public final /* synthetic */ String c;

    public /* synthetic */ b40(d40 d40Var, String str, byte b) {
        this.a = b;
        this.b = d40Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                d40 d40Var = this.b;
                String str = this.c;
                d40Var.f = null;
                pm.h3(new b40(d40Var, str, (byte) 1));
                break;
            default:
                d40 d40Var2 = this.b;
                String str2 = this.c;
                d40Var2.getClass();
                Utilities.g.b(new c40(d40Var2, str2, new ArrayList(d40Var2.n.p2)));
                break;
        }
    }
}
