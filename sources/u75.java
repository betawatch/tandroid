// default package

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class u75 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ v75 c;

    public u75(v75 v75Var, int i, long j) {
        this.c = v75Var;
        this.a = i;
        this.b = j;
    }

    public final void a(x6d x6dVar, b7d b7dVar, b7d b7dVar2, boolean z) {
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        sb.append(b7dVar == null ? "none" : Integer.valueOf(b7dVar.b()));
        sb.append(", clientCloseCode=");
        sb.append(b7dVar2 != null ? Integer.valueOf(b7dVar2.b()) : "none");
        pl.e3(new pt6((Object) this.c, (Object) x6dVar, this.a, (Object) sb.toString(), (byte) 25));
    }

    public final void b(x6d x6dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        ef4.b(sb.toString());
        try {
            pl.e3(new pt6((Object) this, (Object) x6dVar, i, (Object) new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            pl.e3(new qj7((Object) this, (Object) x6dVar, i, (byte) 29));
        }
    }
}
