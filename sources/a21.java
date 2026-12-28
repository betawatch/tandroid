// default package

import java.util.concurrent.Executor;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class a21 {
    public final int a;
    public final h4c b;
    public final int c;
    public final boolean d;
    public final Executor e;
    public final tb9 f;

    public a21(int i, h4c h4cVar, int i2, boolean z, Executor executor, tb9 tb9Var) {
        this.a = i;
        this.b = h4cVar;
        this.c = i2;
        this.d = z;
        this.e = executor;
        this.f = tb9Var;
    }

    public final oi a(h11 h11Var, g11 g11Var) {
        ibe ibeVar = new ibe();
        u3c u3cVar = new u3c();
        u3cVar.call = this.b;
        u3cVar.time_ms = h11Var.c;
        u3cVar.scale = 0;
        int i = h11Var.b;
        if (i != 0) {
            u3cVar.flags |= 1;
            u3cVar.video_channel = i;
            u3cVar.video_quality = h11Var.d;
        }
        ibeVar.location = u3cVar;
        ibeVar.offset = 0L;
        ibeVar.limit = i != 0 ? TLObject.FLAG_19 : 131072;
        return new oi(this, ConnectionsManager.getInstance(this.a).sendRequest(ibeVar, new y11(this, g11Var, (byte) 0), 2, 2, this.c), (byte) 2);
    }

    public final void b(u01 u01Var) {
        boolean z = this.d;
        int i = this.a;
        if (!z) {
            this.e.execute(new tu(u01Var, ConnectionsManager.getInstance(i).getCurrentTimeMillis(), (byte) 4));
        } else {
            c8e c8eVar = new c8e();
            c8eVar.call = this.b;
            ConnectionsManager.getInstance(i).sendRequest(c8eVar, new n(this, u01Var, (byte) 29), 2, 2, this.c);
        }
    }
}
