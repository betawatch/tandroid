// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d42 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e42 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ d42(e42 e42Var, String str, int i, byte b) {
        this.a = b;
        this.b = e42Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                e42 e42Var = this.b;
                String str = this.c;
                int i = this.d;
                e42Var.getClass();
                nm.h3(new d42(e42Var, str, i, (byte) 1));
                break;
            default:
                e42 e42Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                e42Var2.getClass();
                int i3 = b6f.w0;
                Utilities.g.b(new z01(e42Var2, str2, new ArrayList(hx2.r(i3).c0.values()), new ArrayList(hx2.r(i3).i0), i3, i2));
                break;
        }
    }
}
