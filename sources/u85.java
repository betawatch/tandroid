// default package

import org.json.JSONException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class u85 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ v85 c;

    public u85(v85 v85Var, int i, long j) {
        this.c = v85Var;
        this.a = i;
        this.b = j;
    }

    public final void a(x7g x7gVar, b8g b8gVar, b8g b8gVar2, boolean z) {
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        sb.append(b8gVar == null ? "none" : Integer.valueOf(b8gVar.b()));
        sb.append(", clientCloseCode=");
        sb.append(b8gVar2 != null ? Integer.valueOf(b8gVar2.b()) : "none");
        pm.h3(new jt6((Object) this.c, (Object) x7gVar, this.a, (Object) sb.toString(), (byte) 25));
    }

    public final void b(x7g x7gVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        qe4.b(sb.toString());
        try {
            pm.h3(new jt6((Object) this, (Object) x7gVar, i, (Object) l8i.c(str), (byte) 26));
        } catch (JSONException unused) {
            pm.h3(new t85((Object) this, (Object) x7gVar, i, (byte) 0));
        }
    }
}
