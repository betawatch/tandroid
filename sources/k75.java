// default package

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class k75 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ l75 c;

    public k75(l75 l75Var, int i, long j) {
        this.c = l75Var;
        this.a = i;
        this.b = j;
    }

    public final void a(h5d h5dVar, l5d l5dVar, l5d l5dVar2, boolean z) {
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        sb.append(l5dVar == null ? "none" : Integer.valueOf(l5dVar.b()));
        sb.append(", clientCloseCode=");
        sb.append(l5dVar2 != null ? Integer.valueOf(l5dVar2.b()) : "none");
        ol.d3(new dt6((Object) this.c, (Object) h5dVar, this.a, (Object) sb.toString(), (byte) 25));
    }

    public final void b(h5d h5dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        ue4.b(sb.toString());
        try {
            ol.d3(new dt6((Object) this, (Object) h5dVar, i, (Object) new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            ol.d3(new ej7((Object) this, (Object) h5dVar, i, (byte) 29));
        }
    }
}
