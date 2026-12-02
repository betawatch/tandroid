// default package

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class l75 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ m75 c;

    public l75(m75 m75Var, int i, long j) {
        this.c = m75Var;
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
        ol.d3(new et6((Object) this.c, (Object) i5dVar, this.a, (Object) sb.toString(), (byte) 25));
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
            ol.d3(new et6((Object) this, (Object) i5dVar, i, (Object) new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            ol.d3(new fj7((Object) this, (Object) i5dVar, i, (byte) 29));
        }
    }
}
