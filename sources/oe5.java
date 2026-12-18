// default package

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class oe5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ pe5 c;

    public oe5(pe5 pe5Var, int i, long j) {
        this.c = pe5Var;
        this.a = i;
        this.b = j;
    }

    public final void a(ekd ekdVar, ikd ikdVar, ikd ikdVar2, boolean z) {
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        sb.append(ikdVar == null ? "none" : Integer.valueOf(ikdVar.b()));
        sb.append(", clientCloseCode=");
        sb.append(ikdVar2 != null ? Integer.valueOf(ikdVar2.b()) : "none");
        cm.f3(new i17((Object) this.c, (Object) ekdVar, this.a, (Object) sb.toString(), (byte) 25));
    }

    public final void b(ekd ekdVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        pj4.b(sb.toString());
        try {
            cm.f3(new i17((Object) this, (Object) ekdVar, i, (Object) new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            cm.f3(new ir7((Object) this, (Object) ekdVar, i, (byte) 29));
        }
    }
}
