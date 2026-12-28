// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t42 b;
    public final /* synthetic */ String c;

    public /* synthetic */ cc2(t42 t42Var, String str, byte b) {
        this.a = b;
        this.b = t42Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                t42 t42Var = this.b;
                String str = this.c;
                t42Var.getClass();
                nm.h3(new cc2(t42Var, str, (byte) 1));
                break;
            default:
                t42 t42Var2 = this.b;
                String str2 = this.c;
                t42Var2.h = null;
                Utilities.g.b(new up1(t42Var2, str2, new ArrayList(((dc2) t42Var2.n).w), (byte) 15));
                break;
        }
    }
}
