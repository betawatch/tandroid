// default package

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class a85 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ b85 c;

    public a85(b85 b85Var, int i, long j) {
        this.c = b85Var;
        this.a = i;
        this.b = j;
    }

    public final void a(e7d e7dVar, i7d i7dVar, i7d i7dVar2, boolean z) {
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        sb.append(i7dVar == null ? "none" : Integer.valueOf(i7dVar.b()));
        sb.append(", clientCloseCode=");
        sb.append(i7dVar2 != null ? Integer.valueOf(i7dVar2.b()) : "none");
        ul.e3(new vt6((Object) this.c, (Object) e7dVar, this.a, (Object) sb.toString(), (byte) 25));
    }

    public final void b(e7d e7dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        if4.b(sb.toString());
        try {
            ul.e3(new vt6((Object) this, (Object) e7dVar, i, (Object) new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            ul.e3(new wj7((Object) this, (Object) e7dVar, i, (byte) 29));
        }
    }
}
