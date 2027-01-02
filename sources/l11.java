// default package

import java.util.concurrent.Executor;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class l11 {
    public final int a;
    public final j0c b;
    public final int c;
    public final boolean d;
    public final Executor e;
    public final jx8 f;

    public l11(int i, j0c j0cVar, int i2, boolean z, Executor executor, jx8 jx8Var) {
        this.a = i;
        this.b = j0cVar;
        this.c = i2;
        this.d = z;
        this.e = executor;
        this.f = jx8Var;
    }

    public final ri a(s01 s01Var, r01 r01Var) {
        one oneVar = new one();
        vzb vzbVar = new vzb();
        vzbVar.call = this.b;
        vzbVar.time_ms = s01Var.c;
        vzbVar.scale = 0;
        int i = s01Var.b;
        if (i != 0) {
            vzbVar.flags |= 1;
            vzbVar.video_channel = i;
            vzbVar.video_quality = s01Var.d;
        }
        oneVar.location = vzbVar;
        oneVar.offset = 0L;
        oneVar.limit = i != 0 ? TLObject.FLAG_19 : 131072;
        return new ri(this, ConnectionsManager.getInstance(this.a).sendRequest(oneVar, new j11(this, r01Var, (byte) 0), 2, 2, this.c), (byte) 2);
    }

    public final void b(f01 f01Var) {
        boolean z = this.d;
        int i = this.a;
        if (!z) {
            this.e.execute(new uu(f01Var, ConnectionsManager.getInstance(i).getCurrentTimeMillis(), (byte) 4));
        } else {
            ike ikeVar = new ike();
            ikeVar.call = this.b;
            ConnectionsManager.getInstance(i).sendRequest(ikeVar, new n(this, f01Var, (byte) 29), 2, 2, this.c);
        }
    }
}
