// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i40 b;
    public final /* synthetic */ String c;

    public /* synthetic */ g40(i40 i40Var, String str, byte b) {
        this.a = b;
        this.b = i40Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                i40 i40Var = this.b;
                String str = this.c;
                i40Var.f = null;
                nm.h3(new g40(i40Var, str, (byte) 1));
                break;
            default:
                i40 i40Var2 = this.b;
                String str2 = this.c;
                i40Var2.getClass();
                Utilities.g.b(new h40(i40Var2, str2, new ArrayList(i40Var2.n.p2)));
                break;
        }
    }
}
