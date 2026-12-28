// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class t77 implements Runnable {
    public final /* synthetic */ tub a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ xo6 e;
    public final /* synthetic */ gj7 f;
    public final /* synthetic */ x77 h;

    public t77(x77 x77Var, tub tubVar, String str, long j, ArrayList arrayList, xo6 xo6Var, gj7 gj7Var) {
        this.h = x77Var;
        this.a = tubVar;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = xo6Var;
        this.f = gj7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x77 x77Var = this.h;
        if (x77Var.I != this) {
            return;
        }
        zqd zqdVar = new zqd();
        zqdVar.channel = gj7.k1(this.a);
        zqdVar.limit = 20;
        zqdVar.offset = 0;
        rub rubVar = new rub();
        int i = rubVar.flags;
        rubVar.flags = i | 1;
        rubVar.q = this.b;
        long j = this.c;
        if (j != 0) {
            rubVar.flags = i | 3;
            rubVar.top_msg_id = (int) j;
        }
        zqdVar.filter = rubVar;
        int i2 = x77Var.m0 + 1;
        x77Var.m0 = i2;
        x77Var.n0 = ConnectionsManager.getInstance(x77Var.f).sendRequest(zqdVar, new vv0((Object) this, i2, (Object) this.d, (Object) this.e, (Object) this.f, (byte) 8));
    }
}
