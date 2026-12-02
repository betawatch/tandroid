// default package

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class q65 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ r65 c;

    public q65(r65 r65Var, int i, long j) {
        this.c = r65Var;
        this.a = i;
        this.b = j;
    }

    public final void a(k4d k4dVar, o4d o4dVar, o4d o4dVar2, boolean z) {
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        sb.append(o4dVar == null ? "none" : Integer.valueOf(o4dVar.b()));
        sb.append(", clientCloseCode=");
        sb.append(o4dVar2 != null ? Integer.valueOf(o4dVar2.b()) : "none");
        gl.d3(new ks6((Object) this.c, (Object) k4dVar, this.a, (Object) sb.toString(), (byte) 25));
    }

    public final void b(k4d k4dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        zd4.b(sb.toString());
        try {
            gl.d3(new ks6((Object) this, (Object) k4dVar, i, (Object) new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            gl.d3(new li7((Object) this, (Object) k4dVar, i, (byte) 29));
        }
    }
}
