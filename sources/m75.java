// default package

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class m75 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ n75 c;

    public m75(n75 n75Var, int i, long j) {
        this.c = n75Var;
        this.a = i;
        this.b = j;
    }

    public final void a(i5d i5dVar, m5d m5dVar, m5d m5dVar2, boolean z) {
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        sb.append(m5dVar == null ? "none" : Integer.valueOf(m5dVar.b()));
        sb.append(", clientCloseCode=");
        sb.append(m5dVar2 != null ? Integer.valueOf(m5dVar2.b()) : "none");
        pl.e3(new ft6((Object) this.c, (Object) i5dVar, this.a, (Object) sb.toString(), (byte) 25));
    }

    public final void b(i5d i5dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        ve4.b(sb.toString());
        try {
            pl.e3(new ft6((Object) this, (Object) i5dVar, i, (Object) new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            pl.e3(new fj7((Object) this, (Object) i5dVar, i, (byte) 29));
        }
    }
}
