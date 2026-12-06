// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class i30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k30 b;
    public final /* synthetic */ String c;

    public /* synthetic */ i30(k30 k30Var, String str, byte b) {
        this.a = b;
        this.b = k30Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                k30 k30Var = this.b;
                String str = this.c;
                k30Var.f = null;
                ul.e3(new i30(k30Var, str, (byte) 1));
                break;
            default:
                k30 k30Var2 = this.b;
                String str2 = this.c;
                k30Var2.getClass();
                Utilities.g.b(new j30(k30Var2, str2, new ArrayList(k30Var2.n.m2)));
                break;
        }
    }
}
