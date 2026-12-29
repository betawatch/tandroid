// default package

import java.util.concurrent.Executor;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class b21 {
    public final int a;
    public final y6c b;
    public final int c;
    public final boolean d;
    public final Executor e;
    public final o79 f;

    public b21(int i, y6c y6cVar, int i2, boolean z, Executor executor, o79 o79Var) {
        this.a = i;
        this.b = y6cVar;
        this.c = i2;
        this.d = z;
        this.e = executor;
        this.f = o79Var;
    }

    public final oi a(i11 i11Var, h11 h11Var) {
        fee feeVar = new fee();
        l6c l6cVar = new l6c();
        l6cVar.call = this.b;
        l6cVar.time_ms = i11Var.c;
        l6cVar.scale = 0;
        int i = i11Var.b;
        if (i != 0) {
            l6cVar.flags |= 1;
            l6cVar.video_channel = i;
            l6cVar.video_quality = i11Var.d;
        }
        feeVar.location = l6cVar;
        feeVar.offset = 0L;
        feeVar.limit = i != 0 ? TLObject.FLAG_19 : 131072;
        return new oi(this, ConnectionsManager.getInstance(this.a).sendRequest(feeVar, new z11(this, h11Var, (byte) 0), 2, 2, this.c), (byte) 2);
    }

    public final void b(v01 v01Var) {
        boolean z = this.d;
        int i = this.a;
        if (!z) {
            this.e.execute(new tu(v01Var, ConnectionsManager.getInstance(i).getCurrentTimeMillis(), (byte) 4));
        } else {
            zae zaeVar = new zae();
            zaeVar.call = this.b;
            ConnectionsManager.getInstance(i).sendRequest(zaeVar, new n(this, v01Var, (byte) 29), 2, 2, this.c);
        }
    }
}
