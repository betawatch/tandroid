// default package

import org.json.JSONException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qf5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ rf5 c;

    public qf5(rf5 rf5Var, int i, long j) {
        this.c = rf5Var;
        this.a = i;
        this.b = j;
    }

    public final void a(z5f z5fVar, d6f d6fVar, d6f d6fVar2, boolean z) {
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        sb.append(d6fVar == null ? "none" : Integer.valueOf(d6fVar.b()));
        sb.append(", clientCloseCode=");
        sb.append(d6fVar2 != null ? Integer.valueOf(d6fVar2.b()) : "none");
        an.h3(new n27((Object) this.c, (Object) z5fVar, this.a, (Object) sb.toString(), (byte) 25));
    }

    public final void b(z5f z5fVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        mk4.b(sb.toString());
        try {
            an.h3(new n27((Object) this, (Object) z5fVar, i, (Object) d6h.c(str), (byte) 26));
        } catch (JSONException unused) {
            an.h3(new pf5((Object) this, (Object) z5fVar, i, (byte) 0));
        }
    }
}
