// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class gw7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ gw7(hw7 hw7Var, String str, byte b) {
        this.a = b;
        this.b = hw7Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                hw7 hw7Var = this.b;
                String str = this.c;
                hw7Var.getClass();
                ul.e3(new gw7(hw7Var, str, r1));
                break;
            default:
                hw7 hw7Var2 = this.b;
                String str2 = this.c;
                u2a u2aVar = hw7Var2.h;
                int i = hw7Var2.n.s;
                u2aVar.g(str2, true, (i == 1 || i == 3) ? (byte) 0 : (byte) 1, true, false, 0L, false, 0, 0);
                Utilities.g.b(new ci7((Object) hw7Var2, (Object) str2, new ArrayList(hw7Var2.n.x), (byte) 18));
                break;
        }
    }
}
