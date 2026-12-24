// default package

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ha5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ ia5 c;

    public ha5(ia5 ia5Var, int i, long j) {
        this.c = ia5Var;
        this.a = i;
        this.b = j;
    }

    public final void a(cdd cddVar, gdd gddVar, gdd gddVar2, boolean z) {
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        sb.append(gddVar == null ? "none" : Integer.valueOf(gddVar.b()));
        sb.append(", clientCloseCode=");
        sb.append(gddVar2 != null ? Integer.valueOf(gddVar2.b()) : "none");
        bm.g3(new rw6((Object) this.c, (Object) cddVar, this.a, (Object) sb.toString(), (byte) 25));
    }

    public final void b(cdd cddVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        zf4.b(sb.toString());
        try {
            bm.g3(new rw6((Object) this, (Object) cddVar, i, (Object) new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            bm.g3(new ga5((Object) this, (Object) cddVar, i, (byte) 0));
        }
    }
}
