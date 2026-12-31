// default package

import java.util.concurrent.Executor;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class q11 {
    public final int a;
    public final c2c b;
    public final int c;
    public final boolean d;
    public final Executor e;
    public final s09 f;

    public q11(int i, c2c c2cVar, int i2, boolean z, Executor executor, s09 s09Var) {
        this.a = i;
        this.b = c2cVar;
        this.c = i2;
        this.d = z;
        this.e = executor;
        this.f = s09Var;
    }

    public final qi a(x01 x01Var, w01 w01Var) {
        gne gneVar = new gne();
        p1c p1cVar = new p1c();
        p1cVar.call = this.b;
        p1cVar.time_ms = x01Var.c;
        p1cVar.scale = 0;
        int i = x01Var.b;
        if (i != 0) {
            p1cVar.flags |= 1;
            p1cVar.video_channel = i;
            p1cVar.video_quality = x01Var.d;
        }
        gneVar.location = p1cVar;
        gneVar.offset = 0L;
        gneVar.limit = i != 0 ? TLObject.FLAG_19 : 131072;
        return new qi(this, ConnectionsManager.getInstance(this.a).sendRequest(gneVar, new o11(this, w01Var, (byte) 0), 2, 2, this.c), (byte) 2);
    }

    public final void b(k01 k01Var) {
        boolean z = this.d;
        int i = this.a;
        if (!z) {
            this.e.execute(new uu(k01Var, ConnectionsManager.getInstance(i).getCurrentTimeMillis(), (byte) 4));
        } else {
            ake akeVar = new ake();
            akeVar.call = this.b;
            ConnectionsManager.getInstance(i).sendRequest(akeVar, new n(this, k01Var, (byte) 29), 2, 2, this.c);
        }
    }
}
